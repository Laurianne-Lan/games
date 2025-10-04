package snake.game;
import java.util.ArrayList;
import java.util.Random;
import java.awt.Color;
import java.util.List;
import java.util.Random;

public class Node {
    private int x;
    private int y;
    private Color color;

    private static List<Color> colors=new ArrayList<>();
    static {//若不使用 static{},么每次创建 Node 对象时，都会执行 “添加颜色” 的操作
        // 添加预定义颜色
        colors.add(Color.PINK);
        colors.add(Color.YELLOW);
        colors.add(Color.GRAY);
        colors.add(Color.MAGENTA);
        colors.add(Color.ORANGE);

        // 添加自定义浅蓝色 lightBlue
        Color lightBlue = new Color(173, 216, 230);
        colors.add(lightBlue);
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    private void randomColor(){
        Random random=new Random();
        int colorIndex = random.nextInt(colors.size());
        color = colors.get(colorIndex);
    }

    public Node(){
        randomColor();
    }

    public Node(int x, int y){
        this.x=x;
        this.y=y;
        randomColor();
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    //随机生成位置
    public void random(){
        Random r=new Random();
        this.x=r.nextInt(40);
        this.y=r.nextInt(40);

    }
}
