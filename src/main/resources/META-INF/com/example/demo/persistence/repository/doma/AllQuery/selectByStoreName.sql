SELECT
    id,
    item_name,
    title,
    store_name,
    purchased_quantity,
    purchased,
    category,
    regist_date,
    update_date
FROM shoppinglist
WHERE store_name = /* storeName */'AEON'
ORDER BY id DESC