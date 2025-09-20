import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;

/**
 * Reads several text input files. Determines whether or not these
 * files are valid according to a format. Describes why the
 * invalid files are invalid via exceptions or a short description
 * printed to the console.
 * 
 * @author Luke Wallack
 */
public class FormatChecker
{
    private double[][] formatGrid;
    private File inputFile;
    private boolean formatStatus; // valid (true) or invalid (false)

    /**
     * Constructor - instantiates formatGrid with values from input files
     * and throws exceptions if the values cannot be assigned to formatGrid.
     * @param filename name of input file to create a FormatChecker for
     * @throws FileNotFoundException when incorrect filename is passed through as a command-line argument
     * @throws InputMismatchException when input file data is not double, or first line are not ints
     * @throws ArrayIndexOutOfBoundsException when input files have too many/little rows/columns
     */
    public FormatChecker(String fileName)
    {
        inputFile = new File(fileName);
        System.out.println(inputFile);

        // By default, formatStatus should be true and only be set to 
        // false once a test fails or an exception occurs.
        formatStatus = true;

        // Try to populate formatGrid with data from the input file, catch any exceptions
        try
        {
            int rows,cols;
            Scanner fileScanner = new Scanner(inputFile);

            String fileHeader = fileScanner.nextLine();
            Scanner fileMetricsScanner = new Scanner(fileHeader);
            rows = fileMetricsScanner.nextInt();
            cols = fileMetricsScanner.nextInt();
            formatGrid = new double[rows][cols];

            // Additional int in input file's header
            if (fileMetricsScanner.hasNextInt())
            {
                formatStatus = false;
                fileScanner.close();
                System.err.println("Additional int in line 1 of input file");
                fileMetricsScanner.close();
                return;
            }
            fileMetricsScanner.close();

            int currentRow = 0;
            while (fileScanner.hasNextLine())
            {
                String currentLine = fileScanner.nextLine();
                Scanner lineScanner = new Scanner(currentLine);

                int currentCol = 0;
                while (lineScanner.hasNext())
                {
                    double currentVal = lineScanner.nextDouble();
                    formatGrid[currentRow][currentCol] = currentVal;
                    currentCol++;
                }

                lineScanner.close();
                currentRow++;
            }

            fileScanner.close();

        } catch (FileNotFoundException exception)
        {
            formatStatus = false;
            System.err.println(exception);
        } catch (InputMismatchException exception)
        {
            formatStatus = false;
            System.err.println(exception);
        } catch (ArrayIndexOutOfBoundsException exception)
        {
            formatStatus = false;
            System.err.println(exception);
        }
    }

    /**
     * Checks the already instantiated file to see if it matches the valid file format or not.
     * Prints output to the console determining if the file is valid, or invalid due to
     * exceptions or other conditions.
     */
    public void checkValidFormat()
    {
        // condition checks here

        if (formatStatus == true)
        {
            System.out.println("VALID");
        }
        else
        {
            System.out.println("INVALID");
        }
    }

    /**
     * Program entry point
     * @param args strings denoting the names of files to be used as input
     */
    public static void main(String[] args)
    {
        // Return if program launched without command-line arguments
        if (args.length == 0)
        {
            // no arguments passed
            System.err.println("Usage: java FormatChecker <file1> <file2> <file3> <fileN>");
            return;
        }

        for (int argIndex = 0; argIndex < args.length; argIndex++)
        {
            FormatChecker tempChecker = new FormatChecker(args[argIndex]);
            tempChecker.checkValidFormat();
            System.out.println();
        }
    }
}