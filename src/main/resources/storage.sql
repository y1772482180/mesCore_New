CREATE TABLE equipment (
                           equipment_id INT NOT NULL AUTO_INCREMENT, -- 设备编号
                           equipment_name VARCHAR(100) , -- 设备名称
                           equipment_category VARCHAR(50), -- 设备类型
                           equipment_model VARCHAR(50), -- 设备型号
                           equipment_status int,-- 设备状态
                           equipment_craftteamid INT, -- 设备所属工艺团队编号
                           equipment_userid INT, -- 当前设备使用者编号
                           equipment_prolineid int ,-- 所属生产线编号
                           PRIMARY KEY (equipment_id) -- 设置主键,
);
CREATE TABLE item (
                      item_id INT NOT NULL AUTO_INCREMENT, -- ID，自增主键
                      item_name VARCHAR(100) , -- 名称
                      item_type int, -- 种类
                      item_unit VARCHAR(20), -- 单位
                      item_num FLOAT , -- 数量
                      item_price FLOAT , -- 单价
                      item_priceunit VARCHAR(20), -- 价格单位
                      item_storeresource FLOAT, -- 物品存储消耗的存储单元
                      item_desc TEXT, -- 描述
                      item_storehouseid INT, -- 仓库ID
                      PRIMARY KEY (item_id) -- 设置主键

);
CREATE TABLE transport (
                           id INT AUTO_INCREMENT PRIMARY KEY, -- 假设 id 是一个唯一标识符，类型为整数，自增
                           from_id INT, -- 发货地 ID
                           to_id INT, -- 收货地 ID
                           from_type INT, -- 发货地类型
                           to_type INT, -- 收货地类型
                           status INT, -- 状态
                           create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP, -- 创建时间，默认为当前时间
                           creater_id INT, -- 创建者 ID
                           from_location VARCHAR(255), -- 发货地位置
                           to_location VARCHAR(255), -- 收货地位置
                           description TEXT, -- 物品描述
                           manager_id INT -- 管理员 ID
);

CREATE TABLE logisticsteam (
                               logisticsteam_id INT NOT NULL AUTO_INCREMENT, -- 物流团队ID，自增主键
                               logisticsteam_name VARCHAR(100) , -- 名称
                               logisticsteam_type int , -- 类型
                               logisticsteam_desc TEXT, -- 描述
                               PRIMARY KEY (logisticsteam_id) -- 设置主键
);
CREATE TABLE oai (
                     oai_id INT NOT NULL AUTO_INCREMENT, -- 入库出库ID，自增主键
                     oai_type int , -- 入库出库类型
                     oai_locationid INT , -- 入库出库地点ID
                     oai_lotype int, --入库出库地点类型
                     oai_itemid int , -- 入库出库物品id
                     oai_itemnum FLOAT , -- 入库出库物品数量
                     oai_itemunit VARCHAR(20), -- 入库出库物品单位
                     oai_status VARCHAR(50) , -- 入库出库状态
                     oai_transportid INT, -- 所属运输单ID

                     PRIMARY KEY (oai_id) -- 设置主键

);
CREATE TABLE storehouse (
                            storehouse_id INT NOT NULL AUTO_INCREMENT, -- 仓库ID，自增主键
                            storehouse_name VARCHAR(100) , -- 仓库名称
                            storehouse_address VARCHAR(255), -- 仓库地址
                            storehouse_capacity INT , -- 仓库容量，存储单元数量
                            storehouse_type VARCHAR(50), -- 仓库类型
                            storehouse_desc TEXT, -- 仓库描述
                            storehouse_status int , -- 仓库状态
                            storehouse_groupid INT, -- 仓库管理组ID

                            PRIMARY KEY (storehouse_id) -- 设置主键

);
CREATE TABLE supplier (
                          supplier_id INT NOT NULL AUTO_INCREMENT, -- 供应商ID，自增主键
                          supplier_name VARCHAR(100), -- 供应商名称
                          supplier_address VARCHAR(255), -- 供应商地址
                          supplier_phone VARCHAR(20), -- 供应商电话
                          supplier_email VARCHAR(100), -- 供应商邮箱
                          supplier_desc TEXT, -- 供应商描述

                          PRIMARY KEY (supplier_id) -- 设置主键

);
