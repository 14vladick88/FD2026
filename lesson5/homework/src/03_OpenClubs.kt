fun openClubs(remaining: Map<String, Int>): Map<String, Int> =
    remaining.filterValues { seats -> seats > 0 }
