//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    solution(-999);
}

public static void solution(int n) {
    // turn it to String
    String s = String.valueOf(n);
    int digit = 5;
    String result = null;
    int position = 0 ;
    int maxNumber = -8000;

    if(n < 0)
    {
        position = 1 ; //skip the " - "
    }

    for (int i = position; i <= s.length(); i++) {
        if (i == 0) {
            result = digit + s.substring(i);
        } else if (i == s.length()) {
            result = s + digit;
        } else {
            result = s.substring(0, i) + digit + s.substring(i);
        }
        //Turn String back to Int
        int editedNumber = Integer.parseInt(result);

        if(editedNumber > maxNumber)
        {
            maxNumber = editedNumber;
        }
    }
    System.out.println(maxNumber);
}