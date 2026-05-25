-- 插入订单表模拟数据（userId固定为18512345678）
INSERT INTO `orders` (`userId`, `businessId`, `orderDate`, `orderTotal`, `daId`, `orderState`)
VALUES
    ('18512345678', 10001, '2025-12-01 10:20:30', 89.90, 1, 1),
    ('18512345678', 10001, '2025-12-02 12:15:45', 56.80, 1, 0),
    ('18512345678', 10001, '2025-12-09 16:50:40', 112.80, 1, 0),
    ('18512345678', 10002, '2025-12-10 08:45:25', 72.40, 1, 1);

-- 插入订单明细表模拟数据（关联orders表的orderId）
INSERT INTO `orderdetailet` (`orderId`, `foodId`, `quantity`)
VALUES
    (1, 1, 2),
    (1, 2, 1),
    (1, 3, 1),
    (2, 10, 1);