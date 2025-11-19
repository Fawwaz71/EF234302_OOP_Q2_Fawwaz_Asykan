package predictive;

public class Words2SigProto {

    public static void main(String[] args) {

        System.out.print("input: [");
        for (int i = 0; i < args.length; i++) {
            System.out.print(args[i]);
            if (i < args.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");

        System.out.print("output: ");
        for (int i = 0; i < args.length; i++) {
            String w = args[i];
            String sig = PredictivePrototype.wordToSignature(w);
            System.out.print(sig + " ");
        }
    }
}
