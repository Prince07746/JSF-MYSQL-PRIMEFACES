package todoapp.managedBeans;


import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named("calculatorBean") // Default name will be "calculatorBean" or Giving it an explicit name like there
@RequestScoped
public class CalculatorBean {

    private double number1;
    private double number2;
    private double result;

    public double getNumber1() {
        return number1;
    }

    public void add(){
        result = number1+number2;
    }

    public void subtract(){
        result = number1-number2;
    }

    public void multiply(){
        result = number1*number2;
    }

    public void divide(){
        // Basic check to prevent division by zero error
        if (number2 != 0) {
            result = number1 / number2;
        } else {
            result = 0; // Or handle as an error message later
        }
    }


    // --- Getters and Setters ---

    public void setNumber1(double number1) {
        this.number1 = number1;
    }

    public double getNumber2() {
        return number2;
    }

    public void setNumber2(double number2) {
        this.number2 = number2;
    }

    public double getResult() {
        return result;
    }

    public void setResult(double result) {
        this.result = result;
    }
}
