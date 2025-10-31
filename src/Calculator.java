public class Calculator {
    int fristNumber;
    int secondNumber;
    char operator;
    
    int getResult() {
        int result = 0;
        switch (operator) {
            case '+':
                result = fristNumber + secondNumber;
                break;
            case '-':
                result = fristNumber - secondNumber;
                break;
            case '*':
                result = fristNumber * secondNumber;
                break;
            case '/':
                result = fristNumber / secondNumber;
                break;
        }
        return result;
    }

}
