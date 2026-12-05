i → choose current element
↓
j → search elements after i
↓
a[i] == a[j] ?
↓
duplicate candidate
↓
k → search already-found duplicates
↓
already exists?
YES → ignore
NO  → store + duplicatesCount++