#!/bin/sh
# Compile dan jalankan keenam project berurutan.
set -e
cd "$(dirname "$0")"

for dir in 01-class-diagram-to-code \
           02-checkout-strategy \
           03-three-families \
           04-pattern-overkill \
           06-decision-checklist \
           05-library-reflection; do
    printf '\n\n'
    echo "##############################################################################"
    echo "## $dir"
    echo "##############################################################################"
    sh "$dir/run.sh"
done
