public class LearnStreamsAndLambda
{
    public static void main(String[] args)
    {
        Payment payment = (totalAmount)->
        {
            System.out.println("Hi im paying..");
            return 2*totalAmount;
        };
        payment.paying(1000);
    }
}

interface Payment{
    int paying(int totalAmount);
}

//class UserPayment implements Payment{
//
//    @Override
//    public int paying(int totalAmount) {
//        System.out.println("Hi im paying..");
//        return 2*totalAmount;
//    }
//}
