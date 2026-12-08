//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    int[] array = {1, 1, -1, 1};
    System.out.println(solution(array));
}

public static int solution(int[] a) {
//    int jump = 0;
//    int[] visited = new int[a.length]; // this stores the index that has been gone passed.
//    for(int i = 0 ; i>=0 && i<= a.length -1 ; i = i +a[i])
//    {
//        if(visited[i] == i && i !=0)
//        {
//            return -1;
//        }
//        visited[i] = i;
//        jump++;
//    }
//    return jump;
//
//}

    int jump = 0;
    boolean[] visited = new boolean[a.length];
    for (int i = 0; i >= 0 && i <= a.length - 1; i = i + a[i]) {
        if (visited[i] == true) {
            return -1;
        }
        visited[i] = true; // if been visited mark as true
        jump++;
    }
    return jump;
}

//int jump = 0;
//    for (int i = 0; i>=0 && i <= a.length - 1; i = i+ a[i]) {
//jump++;
//        if(jump > a.length)
//        {
//        return -1;
//        }
//        }
//        return jump;