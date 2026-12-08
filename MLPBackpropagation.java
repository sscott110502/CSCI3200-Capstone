package neuralnetwork;

import java.util.Random;

public class MLPBackpropagation {

    private int inputNodes;
    private int hiddenNodes;
    private int outputNodes;

    private double[][] weightsIH;
    private double[][] weightsHO;

    private double learningRate = 0.1;

    public MLPBackpropagation(
            int inputNodes,
            int hiddenNodes,
            int outputNodes) {

        this.inputNodes = inputNodes;
        this.hiddenNodes = hiddenNodes;
        this.outputNodes = outputNodes;

        weightsIH =
                new double[inputNodes][hiddenNodes];

        weightsHO =
                new double[hiddenNodes][outputNodes];

        initializeWeights();
    }

    private void initializeWeights() {

        Random rand = new Random();

        for(int i=0;i<inputNodes;i++) {

            for(int j=0;j<hiddenNodes;j++) {

                weightsIH[i][j] =
                        rand.nextDouble()-0.5;
            }
        }

        for(int i=0;i<hiddenNodes;i++) {

            for(int j=0;j<outputNodes;j++) {

                weightsHO[i][j] =
                        rand.nextDouble()-0.5;
            }
        }
    }

    private double sigmoid(double x) {

        return 1.0 /
                (1.0 + Math.exp(-x));
    }

    private double sigmoidDerivative(
            double x) {

        return x * (1 - x);
    }

    public void train(
            double[][] inputs,
            double[][] targets,
            int epochs) {

        for(int epoch=0;
            epoch<epochs;
            epoch++) {

            for(int sample=0;
                sample<inputs.length;
                sample++) {

                double[] hidden =
                        new double[hiddenNodes];

                double[] output =
                        new double[outputNodes];

                for(int h=0;
                    h<hiddenNodes;
                    h++) {

                    double sum = 0;

                    for(int i=0;
                        i<inputNodes;
                        i++) {

                        sum +=
                                inputs[sample][i]
                                *
                                weightsIH[i][h];
                    }

                    hidden[h] =
                            sigmoid(sum);
                }

                for(int o=0;
                    o<outputNodes;
                    o++) {

                    double sum = 0;

                    for(int h=0;
                        h<hiddenNodes;
                        h++) {

                        sum +=
                                hidden[h]
                                *
                                weightsHO[h][o];
                    }

                    output[o] =
                            sigmoid(sum);
                }

                double[] outputErrors =
                        new double[outputNodes];

                for(int o=0;
                    o<outputNodes;
                    o++) {

                    outputErrors[o] =
                            targets[sample][o]
                            -
                            output[o];
                }

                double[] hiddenErrors =
                        new double[hiddenNodes];

                for(int h=0;
                    h<hiddenNodes;
                    h++) {

                    double error = 0;

                    for(int o=0;
                        o<outputNodes;
                        o++) {

                        error +=
                                outputErrors[o]
                                *
                                weightsHO[h][o];
                    }

                    hiddenErrors[h] =
                            error;
                }

                for(int h=0;
                    h<hiddenNodes;
                    h++) {

                    for(int o=0;
                        o<outputNodes;
                        o++) {

                        weightsHO[h][o] +=
                                learningRate
                                *
                                outputErrors[o]
                                *
                                sigmoidDerivative(
                                        output[o])
                                *
                                hidden[h];
                    }
                }

                for(int i=0;
                    i<inputNodes;
                    i++) {

                    for(int h=0;
                        h<hiddenNodes;
                        h++) {

                        weightsIH[i][h] +=
                                learningRate
                                *
                                hiddenErrors[h]
                                *
                                sigmoidDerivative(
                                        hidden[h])
                                *
                                inputs[sample][i];
                    }
                }
            }
        }

        System.out.println(
                "Training complete.");
    }

    public double[] predict(
            double[] input) {

        double[] hidden =
                new double[hiddenNodes];

        double[] output =
                new double[outputNodes];

        for(int h=0;
            h<hiddenNodes;
            h++) {

            double sum = 0;

            for(int i=0;
                i<inputNodes;
                i++) {

                sum +=
                        input[i]
                        *
                        weightsIH[i][h];
            }

            hidden[h] =
                    sigmoid(sum);
        }

        for(int o=0;
            o<outputNodes;
            o++) {

            double sum = 0;

            for(int h=0;
                h<hiddenNodes;
                h++) {

                sum +=
                        hidden[h]
                        *
                        weightsHO[h][o];
            }

            output[o] =
                    sigmoid(sum);
        }

        return output;
    }

    public static void main(String[] args) {

        double[][] inputs = {
                {0,0},
                {0,1},
                {1,0},
                {1,1}
        };

        double[][] targets = {
                {0},
                {1},
                {1},
                {0}
        };

        MLPBackpropagation nn =
                new MLPBackpropagation(
                        2,
                        4,
                        1);

        nn.train(
                inputs,
                targets,
                5000);

        for(double[] input : inputs) {

            double[] result =
                    nn.predict(input);

            System.out.println(
                    input[0]
                    + " XOR "
                    + input[1]
                    + " = "
                    + result[0]);
        }
    }
}