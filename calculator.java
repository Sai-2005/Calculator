
import java.awt.Button;
import java.awt.Frame;
import java.awt.Label;
import java.awt.LayoutManager;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.TextEvent;
import java.awt.event.TextListener;
import java.util.Timer;

public class calculator extends Frame implements ActionListener, TextListener {
   Button addBtn = new Button("+");
   Button subBtn;
   Button mulBtn;
   Button divBtn;
   Button eqBtn;
   Button acBtn;
   TextField inputField;
   Label resultLabel;
   private int firstNum = 0;
   private int secondNum = 0;
   private String operator = "";
   private boolean hasFirstNum = false;
   private Timer timer = new Timer();

   calculator() {
      this.addBtn.setBounds(30, 70, 50, 30);
      this.subBtn = new Button("-");
      this.subBtn.setBounds(80, 70, 50, 30);
      this.mulBtn = new Button("X");
      this.mulBtn.setBounds(30, 100, 50, 30);
      this.divBtn = new Button("/");
      this.divBtn.setBounds(80, 100, 50, 30);
      this.eqBtn = new Button("=");
      this.eqBtn.setBounds(130, 70, 50, 30);
      this.acBtn = new Button("AC");
      this.acBtn.setBounds(130, 100, 50, 30);
      this.resultLabel = new Label();
      this.resultLabel.setBounds(30, 30, 150, 20);
      this.inputField = new TextField();
      this.inputField.setBounds(30, 50, 150, 20);
      this.add(this.resultLabel);
      this.add(this.inputField);
      this.add(this.addBtn);
      this.add(this.subBtn);
      this.add(this.mulBtn);
      this.add(this.divBtn);
      this.add(this.eqBtn);
      this.add(this.acBtn);
      this.addBtn.addActionListener(this);
      this.subBtn.addActionListener(this);
      this.mulBtn.addActionListener(this);
      this.divBtn.addActionListener(this);
      this.eqBtn.addActionListener(this);
      this.acBtn.addActionListener(this);
      this.inputField.addTextListener(this);
      this.setSize(220, 180);
      this.setLayout((LayoutManager)null);
      this.setVisible(true);
      this.setTitle("Simple Calculator");
      this.addWindowListener(new calculator$1(this));
   }

   public void actionPerformed(ActionEvent var1) {
      String var2 = this.inputField.getText().trim();
      if (var1.getSource() == this.acBtn) {
         this.resetCalculator();
      } else {
         if (!var2.isEmpty() && !this.hasFirstNum) {
            try {
               this.firstNum = Integer.parseInt(var2);
               this.hasFirstNum = true;
               this.inputField.setText("");
            } catch (NumberFormatException var4) {
               this.resultLabel.setText("Invalid Input");
               return;
            }
         }

         if (var1.getSource() == this.addBtn) {
            this.operator = "+";
         } else if (var1.getSource() == this.subBtn) {
            this.operator = "-";
         } else if (var1.getSource() == this.mulBtn) {
            this.operator = "*";
         } else if (var1.getSource() == this.divBtn) {
            this.operator = "/";
         }

         if (var1.getSource() == this.eqBtn) {
            this.resultLabel.setText("Result: " + this.firstNum);
         }

      }
   }

   public void textValueChanged(TextEvent var1) {
      this.timer.cancel();
      this.timer = new Timer();
      this.timer.schedule(new calculator$2(this), 2500L);
   }

   private void resetCalculator() {
      this.firstNum = 0;
      this.secondNum = 0;
      this.operator = "";
      this.hasFirstNum = false;
      this.resultLabel.setText("");
      this.inputField.setText("");
   }

   public static void main(String[] var0) {
      new calculator();
   }
}
