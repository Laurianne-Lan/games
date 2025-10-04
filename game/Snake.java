package snake.game;
import java.util.LinkedList;

public class Snake {
    private LinkedList<Node>body;
    private Direction direction=Direction.LEFT;
    private boolean isLiving=true;


    public Snake(){
        initSnake();
    }

    //初始化蛇的身体
    private void initSnake(){
        //创建集合
        body=new LinkedList<>();
        //创建六个节点, 添加到集合中
        body.add(new Node(16,20));
        body.add(new Node(17,20));
        body.add(new Node(18,20));
        body.add(new Node(19,20));
        body.add(new Node(20,20));
        body.add(new Node(21,20));

    }
    //蛇沿着蛇头方向移动
    //在蛇头的运动方向添加一个节点, 把蛇尾节点删除(模拟移动位置)
    public void move(){
        if (isLiving){
            //获取蛇头
            Node head=body.getFirst();
            switch(direction){
                case UP:
                    body.addFirst(new Node(head.getX(),head.getY()-1));
                    break;
                case DOWN:
                    body.addFirst(new Node(head.getX(),head.getY()+1));
                    break;
                case LEFT:
                    body.addFirst(new Node(head.getX()-1,head.getY()));
                    break;
                case RIGHT:
                    body.addFirst(new Node(head.getX()+1,head.getY()));
                    break;
            }
            //删除最后的节点
            body.removeLast();

            //判断蛇是否撞墙
            head = body.getFirst();
            if(head.getX()<0||head.getY()<0||head.getX()>=40||head.getY()>=40){
                isLiving=false;
            }

            //判断蛇是否碰到自己身体
            for(int i=1;i<body.size();i++){
                Node node=body.get(i);
                if(head.getX()==node.getX()&&head.getY()==node.getY()){
                    isLiving=false;
                }
            }

        }
    }

    public LinkedList<Node> getBody() {
        return body;
    }

    public void setBody(LinkedList<Node> body) {
        this.body = body;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }
    //吃食物-添加节点
    public void eat(Node food){
        Node head=body.getFirst();
        switch(direction) {
            case UP:
                body.add(new Node(head.getX(), head.getY() - 1));
                break;
            case DOWN:
                body.add(new Node(head.getX(), head.getY() + 1));
                break;
            case LEFT:
                body.add(new Node(head.getX() - 1, head.getY()));
                break;
            case RIGHT:
                body.add(new Node(head.getX() + 1, head.getY()));
                break;


        }
    }
}
