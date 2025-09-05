CREATE TABLE ProcessGroup (
                               process_group_id INT NOT NULL AUTO_INCREMENT, -- 工艺组ID，设为自增主键
                               process_group_name VARCHAR(255), -- 工艺组名称，非空
                               process_group_description TEXT, -- 工艺组描述，可以为空
                               up_process_group_id INT , -- 上级工艺组ID
                               status INT , -- 工艺组状态，非空
                               PRIMARY KEY (process_group_id) -- 设置主键
);
CREATE TABLE Maintenance (
                                   id INT NOT NULL AUTO_INCREMENT, -- 维修单号，设为自增主键
                                   equipment_id INT , -- 设备编号，非空
                                   status INT , -- 维修状态，非空
                                   description TEXT, -- 维修描述，可以为空
                                   start_time DATETIME, -- 维修开始时间，可以为空
                                   end_time DATETIME, -- 维修结束时间，可以为空
                                   worker_id INT, -- 维修人员编号，可以为空
                                   process_group_id INT, -- 要维修的设备所属工艺组的编号，可以为空
                                   PRIMARY KEY (id) -- 设置主键
);
