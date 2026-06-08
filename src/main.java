void main() {
    // Declaring Variables
    int numToExamine = 7;
    int moduloOutput = 0;

    // Processing and Output
    moduloOutput = numToExamine % 2;

    if(moduloOutput == 1) {
        System.out.println("The number " + numToExamine + " is odd.");
    }

    if(moduloOutput == 0) {
        System.out.println("The number " + numToExamine + " is even.");
    }
}