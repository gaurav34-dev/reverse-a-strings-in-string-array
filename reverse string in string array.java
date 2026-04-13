class Main {
    public static void main(String[] args) {
        String str = "four score and seven years ago";
        String strarray[] = str.split(" ");
        
        for (int i = strarray.length - 1; i >= 0; i--) {
    // Convert String to StringBuilder, reverse it, then back to String
    strarray[i] = new StringBuilder(strarray[i]).reverse().toString();
    System.out.print(strarray[i] + " ");
}
    }
}