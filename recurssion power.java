public static void main(String[]args){
    System.out.println(power(5,9));
}

private static int power(int base, int exponent) {
    if(exponent<0) return 1; 
    return base*power(base,exponent-1);

         // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'power'");
}
