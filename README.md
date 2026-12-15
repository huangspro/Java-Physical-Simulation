# Java-Physical-Simulation

------| 实体抽象：利用类、继承和多态，构建支持不同物质属性的物理实体基类。
    1. The basic class "Body" implements the basic object in the simulation. The "Circle" and "Rectangle" class are extended from Body, with specific implementation of step() methods.

------| 数据管理：使用集合（如ArrayList）统一存储实体对象，运用Math类处理物理公
    2. Using Math class to calculate the collision events and regular movements. Using ArrayList to manage Bodies in World.java.

------| 界面搭建：使用Swing搭建主窗口，合理布局绘图区与控制面板。
    3. Using javax.swing to build upp the simulation window and the JPanal to manage canvas.

------| 核心渲染：实现2D图形可视化。
    4. Using paint() method from javax.swing to render the scene at a fixed frequency.

------| 事件交互：实现事件监听接口，通过鼠标拖拽或按钮控制物体生成与重置。
    5. Using Event listeners to monitor mouse click events. When the left mouse button is clicked, put a circle on the canvas, while a rectangle when the right mouse button is clicked.

    Note: I do not implement the mouse select function because of the movements of those objects will lead to difficulty in mouse selection.

------| 动画循环：利用定时器或多线程，构建固定帧率实现画面实时刷新。
    6. Using Timer in Swing to fix the frequency(fps). A default is 600 fps.

------| 物理机制：实现基础力学积分（重力、速度）及核心的碰撞检测与响应算法,
    7. Using basic integral and Newton's laws to solve the object movements and collision prediction.

------| 数据反馈：在界面实时显示帧率（FPS）、实体数量等运行状态数据。
    8. The real time fps and number of objects are presented on the canvas.




Following is the structure of the project:
------| A.java V.java S,java --> define the acceleration, volcity and displacement.
------| Circle.java Rectangle.java --> extended from Body.java.
------| Utils.java --> implements the basic movement simulation and collision detection.
------| World.java --> manage all the objects using a ArrayList, steps each time step.
------| Main.java --> the entry of the programme.
