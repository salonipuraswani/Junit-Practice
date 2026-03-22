public class PrimeNumber {
    public boolean isPrime(int n){
        boolean result=true;
        if(n<=1){
            return false;
        }
        if(n==2){
            return true;
        }
        for(int i=2;i<=n/2;i++){
            if(n%i==0){
                result=false;
                break;
            }
        }
        return result;
    }
}
