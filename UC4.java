public class UC4 { 
    public static void main(String[] args) {
        String[] bannarray = new String[7];
        bannarray[0] = String.join(" ", "   ***   ", "   ***   ");
        bannarray[1] = String.join(" ", " **   ** ", " **   ** ");
        bannarray[2] = String.join(" ", "**     **", "**     **");
        bannarray[3] = String.join(" ", "**     **", "**     **");
        bannarray[4] = String.join(" ", "**     **", "**     **");
        bannarray[5] = String.join(" ", " **   ** ", " **   ** ");
        bannarray[6] = String.join(" ", "   ***   ", "   ***   ");

        for (String line : bannarray) {
            System.out.println(line);
        }}}