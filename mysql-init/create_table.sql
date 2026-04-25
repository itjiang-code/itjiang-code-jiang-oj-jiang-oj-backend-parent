# 数据库初始化
# @author <a href="https://github.com/liyupi">程序员鱼皮</a>
# @from <a href="https://yupi.icu">编程导航知识星球</a>

-- 创建库
create database if not exists jiang_oj;

-- 切换库
use jiang_oj;

-- 用户表
create table if not exists user
(
    id           bigint auto_increment comment 'id' primary key,
    userAccount  varchar(256)                           not null comment '账号',
    userPassword varchar(512)                           not null comment '密码',
    unionId      varchar(256)                           null comment '微信开放平台id',
    mpOpenId     varchar(256)                           null comment '公众号openId',
    userName     varchar(256)                           null comment '用户昵称',
    userAvatar   varchar(1024)                          null comment '用户头像',
    userProfile  varchar(512)                           null comment '用户简介',
    userRole     varchar(256) default 'user'            not null comment '用户角色：user/admin/ban',
    createTime   datetime     default CURRENT_TIMESTAMP not null comment '创建时间',
    updateTime   datetime     default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间',
    isDelete     tinyint      default 0                 not null comment '是否删除',
    index idx_unionId (unionId)
) comment '用户' collate = utf8mb4_unicode_ci;

-- 题目表
create table if not exists question
(
    id          bigint auto_increment comment 'id' primary key,
    title       varchar(512)                       null comment '标题',
    content     text                               null comment '内容',
    tags        varchar(1024)                      null comment '标签列表（json 数组）',
    answer      text                               null comment '题目答案',
    submitNum   int      default 0                 not null comment '题目提交数',
    acceptedNum int      default 0                 not null comment '题目通过数',
    judgeCase   text                               null comment '判题用例（json 数组）',
    judgeConfig text                               null comment '判题配置（json 对象）',
    thumbNum    int      default 0                 not null comment '点赞数',
    favourNum   int      default 0                 not null comment '收藏数',
    userId      bigint                             not null comment '创建用户 id',
    createTime  datetime default CURRENT_TIMESTAMP not null comment '创建时间',
    updateTime  datetime default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间',
    isDelete    tinyint  default 0                 not null comment '是否删除',
    index idx_userId (userId)
) comment '题目' collate = utf8mb4_unicode_ci;

-- 题目提交表
create table if not exists question_submit
(
    id         bigint auto_increment comment 'id' primary key,
    language   varchar(128)                       not null comment '编程语言',
    code       text                               not null comment '用户代码',
    judgeInfo  text                               null comment '判题信息（json 对象）',
    status     int      default 0                 not null comment '判题状态（0 - 待判题、1 - 判题中、2 - 成功、3 - 失败）',
    questionId bigint                             not null comment '题目 id',
    userId     bigint                             not null comment '创建用户 id',
    createTime datetime default CURRENT_TIMESTAMP not null comment '创建时间',
    updateTime datetime default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间',
    isDelete   tinyint  default 0                 not null comment '是否删除',
    index idx_questionId (questionId),
    index idx_userId (userId)
) comment '题目提交';

-- 帖子表
create table if not exists post
(
    id         bigint auto_increment comment 'id' primary key,
    title      varchar(512)                       null comment '标题',
    content    text                               null comment '内容',
    tags       varchar(1024)                      null comment '标签列表（json 数组）',
    thumbNum   int      default 0                 not null comment '点赞数',
    favourNum  int      default 0                 not null comment '收藏数',
    userId     bigint                             not null comment '创建用户 id',
    createTime datetime default CURRENT_TIMESTAMP not null comment '创建时间',
    updateTime datetime default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间',
    isDelete   tinyint  default 0                 not null comment '是否删除',
    index idx_userId (userId)
) comment '帖子' collate = utf8mb4_unicode_ci;

-- 帖子点赞表（硬删除）
create table if not exists post_thumb
(
    id         bigint auto_increment comment 'id' primary key,
    postId     bigint                             not null comment '帖子 id',
    userId     bigint                             not null comment '创建用户 id',
    createTime datetime default CURRENT_TIMESTAMP not null comment '创建时间',
    updateTime datetime default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间',
    index idx_postId (postId),
    index idx_userId (userId)
) comment '帖子点赞';

-- 帖子收藏表（硬删除）
create table if not exists post_favour
(
    id         bigint auto_increment comment 'id' primary key,
    postId     bigint                             not null comment '帖子 id',
    userId     bigint                             not null comment '创建用户 id',
    createTime datetime default CURRENT_TIMESTAMP not null comment '创建时间',
    updateTime datetime default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间',
    index idx_postId (postId),
    index idx_userId (userId)
) comment '帖子收藏';

-- 插入假数据
-- 用户表假数据
insert into user (userAccount, userPassword, userName, userAvatar, userProfile, userRole) values
('jiang', '123456789', '管理员', 'https://example.com/avatar1.jpg', '系统管理员', 'admin'),
('user1', '123456', '用户1', 'https://example.com/avatar2.jpg', '普通用户', 'user'),
('user2', '123456', '用户2', 'https://example.com/avatar3.jpg', '普通用户', 'user'),
('user3', '123456', '用户3', 'https://example.com/avatar4.jpg', '普通用户', 'user'),
('user4', '123456', '用户4', 'https://example.com/avatar5.jpg', '普通用户', 'user');

-- 题目表假数据
insert into question (title, content, tags, answer, submitNum, acceptedNum, judgeCase, judgeConfig, thumbNum, favourNum, userId) values
('两数之和', '给定一个整数数组 nums 和一个整数目标值 target，请你在该数组中找出和为目标值 target 的那两个整数，并返回它们的数组下标。', '["数组", "哈希表"]', 'class Solution {\n    public int[] twoSum(int[] nums, int target) {\n        Map<Integer, Integer> map = new HashMap<>();\n        for (int i = 0; i < nums.length; i++) {\n            int complement = target - nums[i];\n            if (map.containsKey(complement)) {\n                return new int[] { map.get(complement), i };\n            }\n            map.put(nums[i], i);\n        }\n        return new int[] {};\n    }\n}', 100, 80, '[{"input": "[2,7,11,15]", "output": "[0,1]"}, {"input": "[3,2,4]", "output": "[1,2]"}]', '{"timeLimit": 1000, "memoryLimit": 1048576}', 10, 5, 1),
('反转链表', '给你单链表的头节点 head ，请你反转链表，并返回反转后的链表。', '["链表"]', 'class Solution {\n    public ListNode reverseList(ListNode head) {\n        ListNode prev = null;\n        ListNode curr = head;\n        while (curr != null) {\n            ListNode nextTemp = curr.next;\n            curr.next = prev;\n            prev = curr;\n            curr = nextTemp;\n        }\n        return prev;\n    }\n}', 80, 60, '[{"input": "[1,2,3,4,5]", "output": "[5,4,3,2,1]"}, {"input": "[1,2]", "output": "[2,1]"}]', '{"timeLimit": 1000, "memoryLimit": 1048576}', 8, 4, 1),
('回文数', '给你一个整数 x ，如果 x 是一个回文整数，返回 true ；否则，返回 false 。', '["数学"]', 'class Solution {\n    public boolean isPalindrome(int x) {\n        if (x < 0) return false;\n        int reversed = 0;\n        int original = x;\n        while (x != 0) {\n            int digit = x % 10;\n            reversed = reversed * 10 + digit;\n            x /= 10;\n        }\n        return reversed == original;\n    }\n}', 60, 50, '[{"input": "121", "output": "true"}, {"input": "-121", "output": "false"}, {"input": "10", "output": "false"}]', '{"timeLimit": 1000, "memoryLimit": 1048576}', 6, 3, 2),
('有效的括号', '给定一个只包括 (, ), {, }, [, ] 的字符串 s ，判断字符串是否有效。', '["栈", "字符串"]', 'class Solution {\n    public boolean isValid(String s) {\n        Stack<Character> stack = new Stack<>();\n        for (char c : s.toCharArray()) {\n            if (c == ( || c == { || c == [) {\n                stack.push(c);\n            } else {\n                if (stack.isEmpty()) return false;\n                char top = stack.pop();\n                if ((c == ) && top != () || (c == } && top != {) || (c == ] && top != [)) {\n                    return false;\n                }\n            }\n        }\n        return stack.isEmpty();\n    }\n}', 70, 55, '[{"input": "()", "output": "true"}, {"input": "()[]{}", "output": "true"}, {"input": "(]", "output": "false"}]', '{"timeLimit": 1000, "memoryLimit": 1048576}', 7, 3, 2),
('合并两个有序链表', '将两个升序链表合并为一个新的 升序 链表并返回。新链表是通过拼接给定的两个链表的所有节点组成的。', '["链表"]', 'class Solution {\n    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {\n        ListNode dummy = new ListNode(0);\n        ListNode curr = dummy;\n        while (list1 != null && list2 != null) {\n            if (list1.val < list2.val) {\n                curr.next = list1;\n                list1 = list1.next;\n            } else {\n                curr.next = list2;\n                list2 = list2.next;\n            }\n            curr = curr.next;\n        }\n        curr.next = list1 != null ? list1 : list2;\n        return dummy.next;\n    }\n}', 50, 40, '[{"input": "[1,2,4]", "input2": "[1,3,4]", "output": "[1,1,2,3,4,4]"}, {"input": "[]", "input2": "[]", "output": "[]"}]', '{"timeLimit": 1000, "memoryLimit": 1048576}', 5, 2, 3);

-- 题目提交表假数据
insert into question_submit (language, code, judgeInfo, status, questionId, userId) values
('java', 'class Solution {\n    public int[] twoSum(int[] nums, int target) {\n        for (int i = 0; i < nums.length; i++) {\n            for (int j = i + 1; j < nums.length; j++) {\n                if (nums[i] + nums[j] == target) {\n                    return new int[] { i, j };\n                }\n            }\n        }\n        return new int[] {};\n    }\n}', '{"time": 1, "memory": 39.1, "message": "Accepted"}', 2, 1, 2),
('java', 'class Solution {\n    public ListNode reverseList(ListNode head) {\n        if (head == null || head.next == null) return head;\n        ListNode p = reverseList(head.next);\n        head.next.next = head;\n        head.next = null;\n        return p;\n    }\n}', '{"time": 0, "memory": 38.6, "message": "Accepted"}', 2, 2, 3),
('java', 'class Solution {\n    public boolean isPalindrome(int x) {\n        String s = String.valueOf(x);\n        int left = 0, right = s.length() - 1;\n        while (left < right) {\n            if (s.charAt(left) != s.charAt(right)) {\n                return false;\n            }\n            left++;\n            right--;\n        }\n        return true;\n    }\n}', '{"time": 1, "memory": 39.2, "message": "Accepted"}', 2, 3, 4),
('java', 'class Solution {\n    public boolean isValid(String s) {\n        Stack<Character> stack = new Stack<>();\n        for (char c : s.toCharArray()) {\n            if (c == () stack.push());\n            else if (c == {) stack.push(});\n            else if (c == [) stack.push(]);\n            else if (stack.isEmpty() || stack.pop() != c) return false;\n        }\n        return stack.isEmpty();\n    }\n}', '{"time": 1, "memory": 39.0, "message": "Accepted"}', 2, 4, 5),
('java', 'class Solution {\n    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {\n        if (list1 == null) return list2;\n        if (list2 == null) return list1;\n        if (list1.val < list2.val) {\n            list1.next = mergeTwoLists(list1.next, list2);\n            return list1;\n        } else {\n            list2.next = mergeTwoLists(list1, list2.next);\n            return list2;\n        }\n    }\n}', '{"time": 0, "memory": 38.8, "message": "Accepted"}', 2, 5, 1);

-- 帖子表假数据
insert into post (title, content, tags, thumbNum, favourNum, userId) values
('如何高效学习算法', '学习算法需要系统性的方法，首先要掌握基础数据结构，然后学习经典算法，多做练习，理解算法的时间复杂度和空间复杂度。', '["算法", "学习方法"]', 10, 5, 1),
('Java 并发编程技巧', '并发编程是 Java 中的重要内容，需要理解线程安全、锁机制、线程池等概念，合理使用并发工具类。', '["Java", "并发编程"]', 8, 4, 2),
('Spring Boot 项目最佳实践', 'Spring Boot 项目开发中，要注意配置管理、依赖管理、代码结构等方面，遵循最佳实践可以提高项目质量。', '["Spring Boot", "最佳实践"]', 12, 6, 3),
('前端性能优化策略', '前端性能优化包括减少 HTTP 请求、使用缓存、压缩资源、优化 JavaScript 代码等方面，可以显著提升用户体验。', '["前端", "性能优化"]', 9, 4, 4),
('数据库索引优化', '数据库索引是提高查询性能的关键，需要合理设计索引，避免过度索引，定期维护索引。', '["数据库", "性能优化"]', 7, 3, 5);

-- 帖子点赞表假数据
insert into post_thumb (postId, userId) values
(1, 2),
(1, 3),
(2, 1),
(2, 4),
(3, 1),
(3, 2),
(3, 5),
(4, 1),
(4, 3),
(5, 2);

-- 帖子收藏表假数据
insert into post_favour (postId, userId) values
(1, 2),
(1, 4),
(2, 1),
(3, 1),
(3, 2),
(4, 3),
(5, 2);
