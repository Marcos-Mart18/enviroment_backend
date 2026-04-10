#!/bin/bash

# =============================================================================
# SCRIPT DE PRUEBAS INTEGRALES - Gestión de Ambientes y Horarios
# =============================================================================

BASE_URL="http://localhost:8088"

echo "=============================================="
echo "  PRUEBAS INTEGRALES - API GESTIÓN AMBIENTES"
echo "=============================================="
echo ""

# Función para obtener token
get_token() {
    RESP=$(curl -s -X POST "$BASE_URL/api/auth/login" \
        -H "Content-Type: application/json" \
        -d '{"username":"admin","password":"admin123"}')
    echo "$RESP" | grep -o '"access_token":"[^"]*' | cut -d'"' -f4
}

# Obtener token
echo "=== OBTENIENDO TOKEN ==="
TOKEN=$(get_token)
if [ -z "$TOKEN" ]; then
    echo "❌ ERROR: No se pudo obtener token"
    exit 1
fi
echo "✅ Token obtenido: ${TOKEN:0:40}..."
echo ""

# Contador de pruebas
TESTS_PASSED=0
TESTS_TOTAL=0

# Función para test
run_test() {
    local name="$1"
    local url="$2"
    local method="${3:-GET}"
    local body="$4"
    local expected_code="$5"
    local requires_token="$6"
    
    TESTS_TOTAL=$((TESTS_TOTAL + 1))
    
    echo "--- Test $TESTS_TOTAL: $name ---"
    
    if [ "$requires_token" = "true" ]; then
        if [ "$method" = "POST" ]; then
            RESP=$(curl -s -w "\n%{http_code}" -X POST "$url" \
                -H "Content-Type: application/json" \
                -H "Authorization: Bearer $TOKEN" \
                -d "$body")
        else
            RESP=$(curl -s -w "\n%{http_code}" "$url" \
                -H "Authorization: Bearer $TOKEN")
        fi
    else
        RESP=$(curl -s -w "\n%{http_code}" "$url")
    fi
    
    # Extraer código HTTP
    HTTP_CODE=$(echo "$RESP" | tail -1)
    BODY=$(echo "$RESP" | head -n -1)
    
    if [ "$HTTP_CODE" = "$expected_code" ]; then
        echo "✅ PASS - Código: $HTTP_CODE"
        TESTS_PASSED=$((TESTS_PASSED + 1))
    else
        echo "❌ FAIL - Esperado: $expected_code, Obtenido: $HTTP_CODE"
        echo "   Respuesta: ${BODY:0:200}"
    fi
    echo ""
}

echo "=============================================="
echo "  AUTH TESTS"
echo "=============================================="

run_test "Login - Credenciales válidas" \
    "$BASE_URL/api/auth/login" \
    "POST" \
    '{"username":"admin","password":"admin123"}' \
    "200" \
    "false"

run_test "Login - Credenciales inválidas" \
    "$BASE_URL/api/auth/login" \
    "POST" \
    '{"username":"admin","password":"wrong"}' \
    "401" \
    "false"

echo "=============================================="
echo "  SCHEDULE TESTS (CRUD)"
echo "=============================================="

run_test "Schedule GET sin token" \
    "$BASE_URL/api/v1/schedules" \
    "GET" \
    "" \
    "401" \
    "false"

run_test "Schedule GET con token" \
    "$BASE_URL/api/v1/schedules" \
    "GET" \
    "" \
    "200" \
    "true"

run_test "Schedule POST" \
    "$BASE_URL/api/v1/schedules" \
    "POST" \
    '{"startTime":"23:00:00","endTime":"23:59:00","isActive":true,"idTypeHour":1,"idAcademicSpace":1,"idWeekDay":1}' \
    "201" \
    "true"

# Obtener ID del último schedule para UPDATE/DELETE
SCHEDULE_ID=$(curl -s "$BASE_URL/api/v1/schedules" -H "Authorization: Bearer $TOKEN" | grep -o '"idSchedule":[0-9]*' | head -1 | grep -o '[0-9]*')

if [ -n "$SCHEDULE_ID" ]; then
    run_test "Schedule PUT" \
        "$BASE_URL/api/v1/schedules/$SCHEDULE_ID" \
        "PUT" \
        '{"startTime":"23:30:00","endTime":"23:45:00","isActive":false,"idTypeHour":1,"idAcademicSpace":1,"idWeekDay":1}' \
        "200" \
        "true"
    
    run_test "Schedule DELETE" \
        "$BASE_URL/api/v1/schedules/$SCHEDULE_ID" \
        "DELETE" \
        "" \
        "204" \
        "true"
fi

echo "=============================================="
echo "  ENVIRONMENT TESTS"
echo "=============================================="

run_test "Building GET sin token" \
    "$BASE_URL/v1/api/building" \
    "GET" \
    "" \
    "401" \
    "false"

run_test "Building GET con token" \
    "$BASE_URL/v1/api/building" \
    "GET" \
    "" \
    "200" \
    "true"

run_test "Floor GET con token" \
    "$BASE_URL/v1/api/floor" \
    "GET" \
    "" \
    "200" \
    "true"

run_test "AcademicSpace GET con token" \
    "$BASE_URL/v1/api/academic-space" \
    "GET" \
    "" \
    "200" \
    "true"

run_test "State GET con token" \
    "$BASE_URL/v1/api/state" \
    "GET" \
    "" \
    "200" \
    "true"

echo "=============================================="
echo "  COURSE MODULE TESTS"
echo "=============================================="

run_test "Course GET sin token" \
    "$BASE_URL/api/v1/courses" \
    "GET" \
    "" \
    "401" \
    "false"

run_test "Course GET con token" \
    "$BASE_URL/api/v1/courses" \
    "GET" \
    "" \
    "200" \
    "true"

run_test "Teacher GET sin token" \
    "$BASE_URL/api/v1/teachers" \
    "GET" \
    "" \
    "401" \
    "false"

run_test "Teacher GET con token" \
    "$BASE_URL/api/v1/teachers" \
    "GET" \
    "" \
    "200" \
    "true"

run_test "Group GET (ruta original) con token" \
    "$BASE_URL/group/v1/api" \
    "GET" \
    "" \
    "200" \
    "true"

echo "=============================================="
echo "  RESUMEN"
echo "=============================================="
echo "Tests pasados: $TESTS_PASSED / $TESTS_TOTAL"
echo ""

if [ $TESTS_PASSED -eq $TESTS_TOTAL ]; then
    echo "🎉 ¡TODOS LOS TESTS PASARON!"
else
    echo "⚠️  Algunos tests fallaron"
fi