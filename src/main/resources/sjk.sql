CREATE TABLE UserAP
(
    id       INT AUTO_INCREMENT PRIMARY KEY,
    password VARCHAR(255) NOT NULL
);

-- 创建成员表，假设每个成员有名称和描述
CREATE TABLE Member
(
    member_id  INT AUTO_INCREMENT PRIMARY KEY,
    type       INT,
    ForeignID  INT,
    EmployeeID INT,
    character  INT,         -- 使用JSON类型存储列表数据
    `desc`     VARCHAR(255) -- 假设描述的最大长度为255个字符，你可以根据需要调整
);

-- 创建员工表
CREATE TABLE Employee
(
    employee_id         INT AUTO_INCREMENT PRIMARY KEY,
    name                VARCHAR(255) NOT NULL,
    skill_level         VARCHAR(50),
    work_status         VARCHAR(50),
    work_hours          FLOAT,
    performance_score   FLOAT,
    base_salary         FLOAT,
    bank_account_number VARCHAR(255),
    supervisor_id       INT, -- 直接上级主管的员工ID，作为外键引用自身
    FOREIGN KEY (supervisor_id) REFERENCES Employee (employee_id),
    password            VARCHAR(255) NOT NULL
);

-- 创建员工与成员之间的关联表
CREATE TABLE Employee_Member
(
    employee_id INT,
    member_id   INT,
    PRIMARY KEY (employee_id, member_id)
);

-- 角色表
CREATE TABLE Character
(
    Character_id INT,
    type         INT,
    ForeignID    INT,
    character    INT,          -- 使用JSON类型存储列表数据
    `desc`       VARCHAR(255), -- 假设描述的最大长度为255个字符，你可以根据需要调整
    PRIMARY KEY (Character_id)

);


-- 创建员工与成员之间的关联表
CREATE TABLE Character_Permission
(
    Permission_id INT,
    Character_id  INT,
    PRIMARY KEY (Permission_id, Character_id)
);

CREATE TABLE permission_url
(
    id            INT AUTO_INCREMENT PRIMARY KEY, -- 自动递增的主键ID
    permission_id INT          NOT NULL,          -- 权限ID，不允许为空
    url           VARCHAR(255) NOT NULL           -- URL字符串，不允许为空
);
-- private int id;
--     private int permission_id;
--     private String url;

-- 页面表
CREATE TABLE permission
(
    id          INT AUTO_INCREMENT PRIMARY KEY, -- 自动递增的主键ID
    name        VARCHAR(255) NOT NULL,
    description VARCHAR(255),                   -- 假设描述的最大长度为255个字符，你可以根据需要调整-- URL字符串，不允许为空
    typeGroup   INT          NOT NULL
);

CREATE TABLE roles
(
    id          INT AUTO_INCREMENT PRIMARY KEY, -- 自动递增的主键ID
    name        VARCHAR(100) NOT NULL,          -- 角色名称，不允许为空
    description TEXT,                           -- 角色描述，可以为空
    group_id    INT,                            -- 组ID，可以为空
    type        INT                             -- 类型，可以为空

);
CREATE TABLE role_permissions
(
    role_id       INT NOT NULL,
    permission_id INT NOT NULL

);

CREATE TABLE projects
(
    project_id            INT AUTO_INCREMENT PRIMARY KEY, -- 自动递增的主键ID
    project_name          VARCHAR(255) NOT NULL,          -- 项目名称，不允许为空
    project_description   TEXT,                           -- 项目描述，可以为空
    project_manager       INT,                            -- 项目经理ID
    project_status        VARCHAR(50),                    -- 项目状态
    budget DOUBLE,                                        -- 预算
    project_file          VARCHAR(255),                   -- 项目文件路径或链接
    project_from_id       INT,                            -- 拉取项目的人的ID
    project_to_id         INT,                            -- 项目对接人ID
    begin_date            DATE,                           -- 开始日期
    end_date              DATE,                           -- 结束日期
    main_project_group_id INT                             -- 主项目组ID
);

CREATE TABLE projectGroups
(
    project_group_id          INT AUTO_INCREMENT PRIMARY KEY, -- 自动递增的主键ID
    project_group_name        VARCHAR(255) NOT NULL,          -- 项目组名称，不允许为空
    project_group_description TEXT,                           -- 项目组描述，可以为空
    up_project_group_id       INT,                            -- 上级项目组ID，可以为空
    status                    INT DEFAULT 1,                  -- 状态，默认值为1（表示启用）
    project_id                INT                             -- 绑定的项目ID，可以为空

);
CREATE TABLE Task
(
    task_id          INT AUTO_INCREMENT PRIMARY KEY, -- 任务ID，主键，自动递增
    task_name        VARCHAR(255) NOT NULL,          -- 任务名称
    task_description TEXT,                           -- 任务描述
    task_priority    INT          NOT NULL,          -- 任务优先级
    task_status      INT          NOT NULL,          -- 任务状态
    task_start_date  DATE,                           -- 任务开始日期
    task_end_date    DATE,                           -- 任务结束日期
    assignee_id      INT,                            -- 负责人ID
    process_group_id INT,                            -- 流程组ID
    budget DOUBLE,                                   -- 预算
    file_id          INT,                            -- 文件ID
    projectGroup     INT          NOT NULL
);

CREATE TABLE TaskDependency
(
    task_id            INT NOT NULL, -- 主任务ID
    dependency_task_id INT NOT NULL  -- 依赖的任务ID
);

CREATE TABLE fundRequests (
                              id INT AUTO_INCREMENT, -- 自动递增的主键
                              status TINYINT NOT NULL CHECK (status IN (0, 1, 2, 3)), -- 状态：0=申请中, 1=已通过, 2=已发放, 3=已拒绝
                              applicant INT NOT NULL, -- 经办人
                              fromType INT NOT NULL, -- 组别类型
                              fromId INT NOT NULL, -- 组别ID
                              amount DECIMAL(10, 2) NOT NULL, -- 金额，使用DECIMAL以避免浮点数精度问题
                              creationDate DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP, -- 创建日期，默认当前时间
                              approvalDate DATETIME, -- 审批日期，可以为空（当状态为申请中时）
                              purpose VARCHAR(255) NOT NULL,
                              PRIMARY KEY (id)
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

CREATE TABLE TaskDataInProcess (
                                   id INT AUTO_INCREMENT PRIMARY KEY,
                                   task_id INT NOT NULL,
                                   task_name VARCHAR(255) NOT NULL,
                                   inspection_type VARCHAR(255) NOT NULL,
                                   inspection_date DATE NOT NULL,
                                   defect_type VARCHAR(255),
                                   operator_id VARCHAR(255) ,
                                   created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                   notes VARCHAR(255)
);

CREATE TABLE task_quality_summary (
                                       id INT AUTO_INCREMENT PRIMARY KEY,
                                       task_id INT NOT NULL,
                                       total_records INT NOT NULL,
                                       pass_count INT NOT NULL,
                                       fail_count INT NOT NULL,
                                       pass_rate FLOAT NOT NULL,
                                       defect_distribution JSON,
                                       avg_measurement FLOAT,
                                       std_dev_measurement FLOAT,
                                       min_measurement FLOAT,
                                       max_measurement FLOAT,
                                       operator_summary JSON
);