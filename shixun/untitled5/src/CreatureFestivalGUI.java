import javax.swing.*;
import java.awt.*;

public class CreatureFestivalGUI {
    static JLabel status = new JLabel();
    static JLabel mood = new JLabel();
    static JProgressBar energyBar = new JProgressBar(0,10);
    static JProgressBar happyBar = new JProgressBar(0, 100);
    static Creature momo = new Creature("Momo", 7, 40);
    static Creature luna = new Creature("Luna", 8, 42);
    static int actions = 0, stars = 0;
    static boolean teamworkAwarded = false;
    static JLabel scoreLabel = new JLabel("Stars | 星星: 0     " +
            " Actions | 操作次数: 0/12", SwingConstants.CENTER);
    static final int MAX_ACTIONS = 12;
    static int[] starHistory = new int[MAX_ACTIONS];
    static  int personalBest = 0;
    static Runnable refreshMoom, refreshLuna;

    public static void main(String[] args) {
        JFrame window = new JFrame("Creature Training Grounds");
        window.setSize(960,440);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(new BorderLayout());
        JPanel creatures = new JPanel(new GridLayout(1,2,10,0));
        JPanel header = new JPanel(new GridLayout(2,1));
        header.add(scoreLabel);
        header.add(new JLabel("玩耍: 能量-2 快乐+15  |  休息: 能量+3 快乐-5"
                + "  |  比赛: 能量≥3、快乐≥65 (快乐≥85得2星)"
                + "  |  两只都参赛: +2星"));
        window.add(header, BorderLayout.NORTH);
        JPanel momoPanel = makePanel(momo, Color.PINK, "\u2639", "\u263A");
        JPanel lunaPanel = makePanel(luna, Color.CYAN, "\u2601", "\u2600");
        creatures.add(momoPanel);
        creatures.add(lunaPanel);
        window.add(creatures, BorderLayout.CENTER);
        JButton replay = new JButton("Play Again| 再玩一次" );
        replay.addActionListener(e -> resetGame());
        window.add(replay, BorderLayout.SOUTH);
        window.setVisible(true);
    }

    static void gameAction(Creature c, String action, Runnable refresh) {
        if (actions >= MAX_ACTIONS) return;
        if (action.equals("Play")) {
            if (!c.camPlay()) {
                scoreLabel.setText("Need 2 energy to play! | 玩耍需要至少2点能量！");
                return;
            }
            c.play();
        } else if (action.equals("Rest")) {
            c.rest();
        }else if (action.equals("Snack")){
            c.snack();
        }
        else if (action.equals("Compete")) {
            int earned = c.compete();
            if (earned == 0) {
                scoreLabel.setText("Compete needs 3 energy and 65 happiness!" +
                        "参加比赛需要至少3点能量和65点快乐值");
                return;
            }
            stars += earned;
            if (!teamworkAwarded && momo.competed && luna.competed) {
                stars += 2;
                teamworkAwarded = true;
            }
        }

        actions++;
        starHistory[actions - 1] = stars;
        if (actions < MAX_ACTIONS) {
            scoreLabel.setText("Stars | 星星: " + stars + "     Actions | 操作次数: " + actions + "/" + MAX_ACTIONS);
        } else {
            scoreLabel.setText("Game Over! Your Final Score is | 游戏结束！你的最终得分是 :" + stars);
            scoreLabel.setFont(new Font("Dialog", Font.BOLD,20));
        }
        refresh.run();
        if (actions == MAX_ACTIONS) {
            gameOver();
        }
    }

    static void gameOver() {
        personalBest = Math.max(personalBest, stars);
        String finalScore = "Game Over! Your Final Score is | 游戏结束！你的最终得分是 :\n"
                + stars + "Stars | 星星          Best is" + personalBest + " Stars | 星星";
        JLabel finalScoreLabel = new JLabel(finalScore, SwingConstants.CENTER);
        finalScoreLabel.setFont(new Font("Dialog", Font.BOLD, 22));


        String medal = stars >= 6 ? "金牌GOLD"
        : stars >= 5?"银牌 SILVER"
                :stars >= 4 ? "铜牌 BRONZE" : "继续努力 TRY AGAIN";
        Color medalColor = stars >= 6 ? new Color(195,145,0)
                :stars >= 5? Color.GRAY
                :stars>= 4? new Color(170,95,40):Color.DARK_GRAY;


        JLabel trophy = new JLabel("\uD83C\uDFC6" + medal, SwingConstants.CENTER);
        trophy.setForeground(medalColor);
        trophy.setFont(new Font("Dialog", Font.BOLD, 32));
        if (stars >=7){
            trophy.setText("\u2605\u2605\2605 \uD83C\uDFC6" + "\u51A0\u5198" +
                    "\u2605\u2605\2605");
            trophy.setForeground(new Color(218,165,32));
            trophy.setFont(new Font("Dialog", Font.BOLD,44));
        }

        String starHistoryText = "<html>";
        for (int turn = 1; turn <= MAX_ACTIONS; turn++) {
            starHistoryText += "Turn #" + turn + " - " + starHistory[turn-1] + " Stars";
            starHistoryText += "<br>";
        }
        int first = firstStarAction();
        String firstText = first == -1?"还没有星星 / No stars yet"
                :"回合 / First star: action" + first;
        starHistoryText += firstText;
        starHistoryText += "</html>";
        JLabel starHistoryLabel = new JLabel(starHistoryText);

        JPanel result = new JPanel();
        result.setLayout(new BoxLayout(result, BoxLayout.X_AXIS));
        result.add(trophy);
        result.add(finalScoreLabel);
        result.add(starHistoryLabel);
        JOptionPane.showMessageDialog(null, result,
                "游戏结果 / Game Results",
                JOptionPane.PLAIN_MESSAGE);
    }

    static int firstStarAction(){
        for (int i = 0; i<starHistory.length;i++){
            if (starHistory[i] > 0){
                return i +1;
            }
        }
        return -1;
    }

    static void resetGame(){
        momo.energy = 7;
        momo.happiness = 40;
        momo.competed = false;
        luna.energy = 8;
        luna.happiness = 42;
        luna.competed = false;
        actions = 0;
        stars = 0;
        teamworkAwarded = false;
        java.util.Arrays.fill(starHistory, 0);
        scoreLabel.setFont(new Font("Dialog", Font.PLAIN, 14));
        scoreLabel.setText("星星/ Stars: 0   操作 / Actions: 0/"
        +MAX_ACTIONS + "  最佳/ Best:" + personalBest);
        refreshMoom.run();
        refreshLuna.run();
    }


    static void updateStatus() {
        status.setText("The creature " + momo.name + " has "
                + momo.energy + " Energy, and " + momo.happiness + " Happiness.");
        energyBar.setValue(momo.energy);
        energyBar.setString("Energy: " + momo.energy + "/10");
        happyBar.setValue(momo.happiness);
        happyBar.setString("Happiness: " + momo.happiness + "/100");
        if (momo.happiness >= 50) {
            mood.setText("\u263A");
            mood.setForeground(Color.GREEN);
        } else {
            mood.setText("\u2639");
            mood.setForeground(Color.RED);
        }
    }

    static JPanel makePanel(Creature creature, Color color,
                            String sadFace, String happyFace) {
        JPanel panel = new JPanel(new GridLayout(6,1,5,5));
        panel.setBorder(BorderFactory.createTitledBorder(creature.name));
        panel.setBackground(color);
        JLabel face = new JLabel(creature.happiness >= 50 ? "\u263A" : "\u2639",
                SwingConstants.CENTER);
        face.setFont(new Font("Dialog", Font.PLAIN, 48));
        JLabel status = new JLabel("Energy: " + creature.energy +
                "  Happiness: " + creature.happiness,
                SwingConstants.CENTER);
        JProgressBar energy = new JProgressBar(0, 10);
        JProgressBar happy = new JProgressBar(0, 100);
        energy.setStringPainted(true);
        happy.setStringPainted(true);

        Runnable refresh = () -> {
            face.setText(creature.happiness >= 50 ? happyFace : sadFace);
            face.setForeground(creature.happiness >= 50 ? Color.GREEN : Color.RED);
            status.setText("Energy | 能量: " + creature.energy
                    + "   Happiness | 快乐值 : " + creature.happiness);
            energy.setValue(creature.energy);
            happy.setValue(creature.happiness);
            energy.setString("Energy | 能量: " + creature.energy + "/10");
            happy.setString("Happiness | 快乐值: " + creature.happiness + "/100");
        };

        if (creature == momo) refreshMoom = refresh;
        if (creature ==luna) refreshLuna = refresh;

        JButton rest = new JButton("\u263E Rest | 休息");
        rest.addActionListener(e -> gameAction(creature, "Rest", refresh));
        JButton play = new JButton("\u25B6 Play | 玩耍");
        play.addActionListener(e-> gameAction(creature, "Play", refresh));
        JButton snack = new JButton("\u2615 Snack | 吃点心");
        snack.addActionListener(e -> gameAction(creature,"Snack", refresh));
        JButton compete = new JButton("\u2605 Compete! | 参加比赛");
        compete.addActionListener(e -> gameAction(creature, "Compete", refresh));
        panel.add(face);
        panel.add(status);
        panel.add(rest);
        panel.add(play);
        panel.add(snack);
        panel.add(compete);
        panel.add(energy);
        panel.add(happy);
        refresh.run();
        return panel;
    }
}
