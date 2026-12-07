#!/usr/bin/env bash
# Generates a large import file for performance testing. About 1% of rows are invalid.
# Usage: samples/generate-large.sh [rows] [output-file]
set -euo pipefail

rows="${1:-1000000}"
out="${2:-$(dirname "$0")/large.csv}"

awk -v rows="$rows" 'BEGIN {
  srand(42);
  split("US GB DE FR IL NL ES IT CA AU", countries, " ");
  print "external_id,name,email,country,annual_revenue,created_at";
  for (i = 1; i <= rows; i++) {
    id = sprintf("GEN-%07d", i);
    name = sprintf("Company %d", i);
    email = sprintf("contact%d@company%d.example", i, i);
    country = countries[int(rand() * 10) + 1];
    revenue = sprintf("%.2f", rand() * 5000000);
    created = sprintf("20%02d-%02d-%02d", 15 + int(rand() * 11), int(rand() * 12) + 1, int(rand() * 28) + 1);
    r = rand();
    if (r < 0.0025) {
      email = "not-an-email";
    } else if (r < 0.005) {
      country = "USA";
    } else if (r < 0.0075) {
      revenue = "-" revenue;
    } else if (r < 0.01) {
      created = "2025-02-30";
    }
    printf "%s,%s,%s,%s,%s,%s\n", id, name, email, country, revenue, created;
  }
}' > "$out"

echo "Wrote $rows rows to $out"
