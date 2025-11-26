CREATE TABLE asset_types (
    id INT PRIMARY KEY,
    name VARCHAR(255),
    description VARCHAR(500)
);
INSERT INTO asset_types (id, name, description) VALUES (1, 'Laptop', 'Portable computer');
INSERT INTO asset_types (id, name, description) VALUES (2, 'Monitor', 'Display');

INSERT INTO vendors (id, name, contact, email) VALUES (1, 'Dell', '080-123456', 'support@dell.com');

INSERT INTO employees (id, first_name, last_name, email, department) VALUES (1, 'Asha', 'Iyer', 'asha@example.com', 'IT');

INSERT INTO assets (id, asset_tag, serial_number, model, asset_type_id, vendor_id, purchase_date, purchase_cost, status) VALUES (1, 'ASSET-001', 'SN12345', 'Dell XPS 13', 1, 1, '2024-05-10', 1200.0, 'AVAILABLE');

INSERT INTO maintenance_records (id, asset_id, maintenance_date, description, cost, performed_by) VALUES (1, 1, '2025-01-15', 'Keyboard replacement', 50.0, 'Dell Service Center');
