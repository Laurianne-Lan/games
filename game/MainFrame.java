package snake.game;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.LinkedList;
import java.util.Timer;
import java.util.TimerTask;

public class MainFrame extends JFrame{

    private Snake snake;
    private JPanel jPanel;
    private Timer timer;//定时器, 在规定时间调用蛇移动方法
    private Node food;//食物

    public MainFrame() throws HeadlessException{//MainFrame类的构造方法
        //初始化窗体参数
        initFrame();
        //初始化游戏棋盘
        initGamePanel();
        //初始化蛇
        initSnake();
        //初始化定时器
        initTimer();
        //设置键盘监听, 让蛇随着上下左右方向移动
        setKeyListener();
        //初始化食物
        initFood();

    }
    private void initFood(){
        food= new Node();
        food.random();
    }
    private void setKeyListener(){
        addKeyListener(new KeyAdapter() {
            //当键盘按下时, 会自动调用该方法
            @Override
            public void keyPressed(KeyEvent e) {
                //键盘中的每一个键都有一个编号
                switch(e.getKeyCode()){
                    case KeyEvent.VK_UP:
                        //改变蛇的运动方向
                        if(snake.getDirection()!=Direction.DOWN){
                            snake.setDirection(Direction.UP);}
                        break;
                    case KeyEvent.VK_DOWN:
                        if(snake.getDirection()!=Direction.UP){
                            snake.setDirection(Direction.DOWN);}
                        break;
                    case KeyEvent.VK_LEFT:
                        if(snake.getDirection()!=Direction.RIGHT){
                            snake.setDirection(Direction.LEFT);}
                        break;
                    case KeyEvent.VK_RIGHT:
                        if(snake.getDirection()!=Direction.LEFT){
                            snake.setDirection(Direction.RIGHT);}
                        break;
                }
            }
        });
    }
    private void initTimer(){
        timer = new Timer();

        TimerTask timerTask=new TimerTask(){
            @Override
            public void run(){
                snake.move();
                //判断蛇头是否与食物重合
                Node head=snake.getBody().getFirst();
                if(head.getX()==food.getX()&&head.getY()==food.getY()){
                    snake.eat(food);
                    food=new Node();
                    food.random();
                }
                //重绘游戏棋盘
                jPanel.repaint();
            }
        };
        //每100毫秒执行一次定时任务
        timer.scheduleAtFixedRate(timerTask, 0, 100);

    }
    private void initSnake(){
        snake=new Snake();
    }

    //初始化游戏棋盘
    private void initGamePanel(){
        this.jPanel=new JPanel(){
            //绘制游戏棋盘中内容
            @Override
            public void paint(Graphics g){
                //graphics g 可以看作一个画笔, 提供了很多方法可以来画基本图形
                //绘制40条横线
                for (int i=0;i<40;i++){
                    g.drawLine(0,i*15,600,i*15);
                }
                //绘制40条竖线
                for(int i=0;i<40;i++){
                    g.drawLine(i*15, 0, i*15,600);
                }
                //绘制蛇--看成节点的集合
                LinkedList<Node> body=snake.getBody();
                for(Node node:body){
                    g.fillRect(node.getX()*15, node.getY()*15, 15, 15);
                }
                //绘制食物
                g.setColor(food.getColor()); //
                g.fillRect(food.getX()*15, food.getY()*15, 15, 15);
            }

        };
        //把棋盘添加到MainFrame
        add(jPanel);
    }
    //初始化窗体参数
    private void initFrame(){
        setSize(610, 640);
        setLocation(400,400);
        //设置关闭按钮的作用
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //设置窗口大小不可变
        setResizable(false);

    }
    public static void main(String[] args){
        //创建窗体对象, 并显示
        new MainFrame().setVisible(true);
    }
}
