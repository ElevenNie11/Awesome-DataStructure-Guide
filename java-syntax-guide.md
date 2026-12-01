### Java里的源码根目录
<img width="721" height="236" alt="image" src="https://github.com/user-attachments/assets/b6704992-18f6-4c93-a38a-dd81ad014a40" />

如果在写`package Graph;`，而编辑器报错的时候，通常是由于Java Projects面板把Graph文件夹标成了源码根目录

因此`Graph/DepthFirstSearch.java`在Java看来位于源码根目录的顶层，属于默认包，预期包名就是 ""；但文件里声明了`package Graph;`，所以才会报错

#### ✅解决方案一：如果想保留`package Graph;`，应把Graph的上一级项目目录设为源码根目录，让Graph成为包目录
把项目根目录设为源码根目录，Graph就会作为包目录，**设置`java.project.sourcePaths为["."]`**即可，具体步骤如下：

直接在根目录里建`.vscode`文件夹，并且新增文件`.settings.json`

填入代码：
````
   {
     "java.project.sourcePaths": ["."]
   }
````

<img width="493" height="191" alt="image" src="https://github.com/user-attachments/assets/92d957d9-900a-4645-b36e-fda6ccd3b652" />

按`Ctrl+Shift+P`打开命令面板

输入`Java: Clean Java Language Server Workspace`，点击出现的同名命令

<img width="440" height="134" alt="image" src="https://github.com/user-attachments/assets/6b2d7df7-fbf5-42d6-9d18-8469c2152b8e" />

如果弹出确认提示，选择`Restart and delete`（重启并清理工作区缓存）

<img width="497" height="158" alt="image" src="https://github.com/user-attachments/assets/ec3b6e1e-9ab0-48f7-82d9-5d9c00b0bd65" />

如果没有自动重新加载，再按`Ctrl+Shift+P`，输入并运行`Developer: Reload Window`

#### ✅解决方案二：直接删除
- 在资源管理器中右键Recursion文件夹，运行`Java: Remove Folder from Java Source Path`
<img width="684" height="492" alt="image" src="https://github.com/user-attachments/assets/3a161b0f-24cd-4afb-ba75-69eabd6b02db" />

- 再右键项目根目录Awesome-DataStructure-Guide，运行`Java: Add Folder to Java Source Path`

---

### `public static int[] twoSum(int[] nums, int target)`
- `static`：静态方法，可以通过类名调用，不必先创建对象
- `int[]`：返回类型，表示方法返回一个整数数组
- `int[] nums`：参数 nums 是整数数组

---

### `Map<Integer, Integer> indexMap = new HashMap<>();` 声明并创建一个哈希表
- `Map<K, V>` 表示键值对集合，K是键的类型，V是值的类型
- `Integer, Integer` 表示这个表里，键和值都是整数
- 这里用数字作为键、数字的下标作为值
- `new HashMap<>()` 创建实际的哈希表
- `<>`是菱形语法，Java会根据左边的 `Map<Integer, Integer>` 推断类型

---

### `HashMap` 的内置函数：
- `containsKey(complement)`：检查哈希表中是否已经有键complement
- `indexMap.get(complement)`：取出补数对应的下标
- `new int[]{...}`：创建一个新的整数数组，并用花括号里的值初始化
- return立刻结束方法并**返回数组**，返回的两个下标分别是：之前找到的补数下标，以及当前数字的下标
- `indexMap.put(nums[i], i)`作用：如果还没找到配对，就把当前数字和它的下标放进哈希表

### `List<>`
`List`是Java中表示**有序集合**的接口，它可以按顺序保存多个元素，并允许通过下标访问，常用实现是`ArrayList`
````java
    List<Integer> result = new ArrayList<>();
    result.add(5);
    result.add(6);
    System.out.println(result.get(0)); // 5
````
![alt List和数组的区别](List和数组的区别.png)

### `toString()` 函数
当函数返回的是`List<String>`时，`System.out.println`会调用它的`toString()`方法，所以**输出不用写 for 循环**

当然也可以写，如下：
````java
    List<String> result = buildArray(target, n);
    for(int i = 0; i < result.size(); i++){
        System.out.println(result.get(i));
    }
````

### 【自增自减】在用数组当栈的用法中的注意事项
- `data[--top] = value;`   //先自减,再使用
- `data[++top] = value;`   //先自增,再使用
- `data[top--] = value;`   //先使用,再自减
- `data[top++] = value;`   //先使用,再自增

### 总结【加入操作】方法
- `list.add()`
- `stack.push()`
- `arr[index++]`

### 总结【查看操作】方法
- `list.get()`
- `stack.peek()`  查看**栈顶**元素
- `arr[index]`

### 关于得到一个【数据结构的大小】方法
- `list.size()`
- `stack.size()`
- `arr.length`

### 普通for循环和增加for循环
#### 普通for循环
````java
    for(int i = 0; i < students.length; i++){
        int student = students[i];
        System.out.println(student);
    }
````
#### 增强for循环
`for(int student : students)`是Java的增强for循环，也叫*foreach*，它会依次取出students数组里的每个值，并把当前值放进变量student
````java
    int[] students = {1, 1, 0, 0};
    for(int student : students){
        System.out.println(student);
    }
````

---

### `import java.util.*;`

````java
import java.util.ArrayList;
import java.util.List;
import java.util.ArrayDeque;
import java.util.Deque;
````

这四行分别导入了两组集合类型：

- `ArrayList`和`List`：用于顶点的邻接表，保存它相连的顶点
- `ArrayDeque`和`Deque`：用于DFS的栈，暂存待访问的顶点

虽然变量名叫stack，但“栈”描述的是后进先出的使用方式，不一定要用名为Stack的类。`Deque`是**双端队列**接口，也能用`push`、`pop`来实现栈操作

---

### Java-接口和实现类
#### 接口规定“能做什么”，实现类负责“具体怎么做”
#### 接口理解为一份“操作规范”，把实现类理解为“按这份规范做出来的具体工具”
````java
import java.util.ArrayList;
import java.util.List;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Deque;

import java.util.HashMap;
import java.util.Map;

````

![alt 接口和实现类](interface.png)

#### 【须知】
- `List` 规定了列表应该支持添加、读取、删除元素等操作
- `ArrayList` 则用动态数组来实现这些操作，接口本身不能直接创建对象
- 要创建具体对象，需要用实现类

#### 【示例】
````java
List<String> names = new List<>(); // 错误：List是接口，接口本身不可以创建对象
````

````java
List<String> names = new ArrayList<>(); // 正确：要创建具体对象，需要用实现类
names.add("小明");
System.out.println(names.get(0));
````

- 这里变量类型是`List`，实际创建的对象是`ArrayList`
- 所以names可以调用`List`接口规定的方法
- 而这些方法具体由`ArrayList`来执行

#### 【注意】：变量声明为接口类型后，只能直接调用该接口提供的方法，不能直接调用实现类独有的方法！

---

## 🚀📚Java常用集合接口里规定的方法
### 接口规定可以使用哪些操作，具体实现由实现类提供
例如：
````java
Map<String, Integer> map = new HashMap<>();
Queue<String> queue = new ArrayDeque<>();
List<String> list = new ArrayList<>();
````
### #01. `Map<K, V>`：键值映射 / 常见实现类：`HashMap`

| 方法 | 用途 | 示例 |
|---|---|---|
| `put(key, value)` | 添加或更新键值 | `map.put("A", 2);` |
| `get(key)` | 根据键获取值；键不存在时返回 `null` | `map.get("A");` |
| `containsKey(key)` | 判断是否包含指定键 | `map.containsKey("A");` |
| `remove(key)` | 删除指定键值对 | `map.remove("A");` |
| `size()` | 获取键值对数量 | `map.size();` |
| `isEmpty()` | 判断是否为空 | `map.isEmpty();` |



### #02.  `Queue<E>`：队列 / 常见实现类：`ArrayDeque`

| 方法 | 用途 | 示例 |
|---|---|---|
| `offer(element)` | 将元素加入队尾 | `queue.offer("A");` |
| `poll()` | 取出并移除队头元素；队列为空时返回 `null` | `queue.poll();` |
| `peek()` | 查看队头元素但不移除；队列为空时返回 `null` | `queue.peek();` |
| `isEmpty()` | 判断队列是否为空 | `queue.isEmpty();` |
| `size()` | 获取队列中的元素数量 | `queue.size();` |

### #03. `List<E>`：有序列表 / 常见实现类：`ArrayList`

| 方法 | 用途 | 示例 |
|---|---|---|
| `add(element)` | 在列表末尾添加元素 | `list.add("A");` |
| `get(index)` | 获取指定位置的元素 | `list.get(0);` |
| `set(index, element)` | 替换指定位置的元素 | `list.set(0, "B");` |
| `remove(index)` | 删除指定位置的元素 | `list.remove(0);` |
| `size()` | 获取元素数量 | `list.size();` |
| `isEmpty()` | 判断列表是否为空 | `list.isEmpty();` |

---

### `System.out.println(Arrays.toString(arr));`
- 这行代码的作用是：把数组arr转成容易阅读的**字符串**，然后打印出来
- `Arrays.toString(arr)`：把数组中的元素转换成字符串：例如 {1, 2, 3} 会变成 "[1, 2, 3]"
- 使用`Arrays.toString`需要在文件开头导入**Arrays**：`import java.util.Arrays;`
- 如果直接写`System.out.println(arr);`，不会显示数组元素，而会显示类似 [I@...  的标识

---

### `List<List<Integer>> buckets = new ArrayList<>();` 是什么意思？
这行Java代码声明并创建了一个“装着多个整数列表的列表”，可以从里往外看：
- `Integer`：整数对象类型
- `List<Integer>`：一个装着整数的列表，相当于一个桶
- `List<List<Integer>>`：一个装着多个桶的列表
- `new ArrayList<>()`：创建外层列表；`<>`表示Java根据左边的类型自动推断类型
在桶排序里，每个内层列表就是一个桶，例如：
````java
buckets.add(new ArrayList<>()); // 新建一个桶
buckets.get(0).add(5);          // 把 5 放进第一个桶
````