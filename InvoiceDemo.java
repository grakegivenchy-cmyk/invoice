import java.util.Scanner;

public class InvoiceDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Bill To - Name:");
        String billName = sc.nextLine();
        System.out.println("Enter Bill To - Address (single line):");
        String billAddr = sc.nextLine();
        System.out.println("Enter Bill To - GSTIN:");
        String billGstin = sc.nextLine();
        System.out.println("Enter Bill To - Contact:");
        String billContact = sc.nextLine();
        System.out.println("Enter Bill To - Email:");
        String billEmail = sc.nextLine();

        System.out.println("\nEnter Ship To - Name:");
        String shipName = sc.nextLine();
        System.out.println("Enter Ship To - Address (single line):");
        String shipAddr = sc.nextLine();
        System.out.println("Enter Ship To - GSTIN:");
        String shipGstin = sc.nextLine();
        System.out.println("Enter Ship To - Contact:");
        String shipContact = sc.nextLine();
        System.out.println("Enter Ship To - Email:");
        String shipEmail = sc.nextLine();

        double discountPercent = 0.6368;

        // P1
        System.out.println("\nProduct 1 - Product Code:");
        String p1Code = sc.nextLine();
        System.out.println("Product 1 - Product Name:");
        String p1Name = sc.nextLine();
        System.out.println("Product 1 - HSN code:");
        String p1Hsn = sc.nextLine();
        System.out.println("Product 1 - Quantity (integer):");
        int p1Qty = Integer.parseInt(sc.nextLine());
        System.out.println("Product 1 - Units :");
        String p1Units = sc.nextLine();
        System.out.println("Product 1 - Rate (per unit):");
        double p1Rate = Double.parseDouble(sc.nextLine());
        System.out.println("Product 1 - Tax % :");
        double p1TaxPct = Double.parseDouble(sc.nextLine());

        // P2
        System.out.println("\nProduct 2 - Product Code:");
        String p2Code = sc.nextLine();
        System.out.println("Product 2 - Product Name:");
        String p2Name = sc.nextLine();
        System.out.println("Product 2 - HSN code:");
        String p2Hsn = sc.nextLine();
        System.out.println("Product 2 - Quantity (integer):");
        int p2Qty = Integer.parseInt(sc.nextLine());
        System.out.println("Product 2 - Units (e.g. nos):");
        String p2Units = sc.nextLine();
        System.out.println("Product 2 - Rate (per unit):");
        double p2Rate = Double.parseDouble(sc.nextLine());
        System.out.println("Product 2 - Tax % (e.g. 5):");
        double p2TaxPct = Double.parseDouble(sc.nextLine());

        // P3
        System.out.println("\nProduct 3 - Product Code:");
        String p3Code = sc.nextLine();
        System.out.println("Product 3 - Product Name:");
        String p3Name = sc.nextLine();
        System.out.println("Product 3 - HSN code:");
        String p3Hsn = sc.nextLine();
        System.out.println("Product 3 - Quantity (integer):");
        int p3Qty = Integer.parseInt(sc.nextLine());
        System.out.println("Product 3 - Units :");
        String p3Units = sc.nextLine();
        System.out.println("Product 3 - Rate (per unit):");
        double p3Rate = Double.parseDouble(sc.nextLine());
        System.out.println("Product 3 - Tax % :");
        double p3TaxPct = Double.parseDouble(sc.nextLine());

        // P4
        System.out.println("\nProduct 4 - Product Code:");
        String p4Code = sc.nextLine();
        System.out.println("Product 4 - Product Name:");
        String p4Name = sc.nextLine();
        System.out.println("Product 4 - HSN code:");
        String p4Hsn = sc.nextLine();
        System.out.println("Product 4 - Quantity (integer):");
        int p4Qty = Integer.parseInt(sc.nextLine());
        System.out.println("Product 4 - Units :");
        String p4Units = sc.nextLine();
        System.out.println("Product 4 - Rate (per unit):");
        double p4Rate = Double.parseDouble(sc.nextLine());
        System.out.println("Product 4 - Tax % :");
        double p4TaxPct = Double.parseDouble(sc.nextLine());

        // P5
        System.out.println("\nProduct 5 - Product Code:");
        String p5Code = sc.nextLine();
        System.out.println("Product 5 - Product Name:");
        String p5Name = sc.nextLine();
        System.out.println("Product 5 - HSN code:");
        String p5Hsn = sc.nextLine();
        System.out.println("Product 5 - Quantity (integer):");
        int p5Qty = Integer.parseInt(sc.nextLine());
        System.out.println("Product 5 - Units (e.g. nos):");
        String p5Units = sc.nextLine();
        System.out.println("Product 5 - Rate (per unit):");
        double p5Rate = Double.parseDouble(sc.nextLine());
        System.out.println("Product 5 - Tax % :");
        double p5TaxPct = Double.parseDouble(sc.nextLine());

        // P6
        System.out.println("\nProduct 6 - Product Code:");
        String p6Code = sc.nextLine();
        System.out.println("Product 6 - Product Name:");
        String p6Name = sc.nextLine();
        System.out.println("Product 6 - HSN code:");
        String p6Hsn = sc.nextLine();
        System.out.println("Product 6 - Quantity (integer):");
        int p6Qty = Integer.parseInt(sc.nextLine());
        System.out.println("Product 6 - Units :");
        String p6Units = sc.nextLine();
        System.out.println("Product 6 - Rate (per unit):");
        double p6Rate = Double.parseDouble(sc.nextLine());
        System.out.println("Product 6 - Tax % :");
        double p6TaxPct = Double.parseDouble(sc.nextLine());

        // P7
        System.out.println("\nProduct 7 - Product Code:");
        String p7Code = sc.nextLine();
        System.out.println("Product 7 - Product Name:");
        String p7Name = sc.nextLine();
        System.out.println("Product 7 - HSN code:");
        String p7Hsn = sc.nextLine();
        System.out.println("Product 7 - Quantity (integer):");
        int p7Qty = Integer.parseInt(sc.nextLine());
        System.out.println("Product 7 - Units :");
        String p7Units = sc.nextLine();
        System.out.println("Product 7 - Rate (per unit):");
        double p7Rate = Double.parseDouble(sc.nextLine());
        System.out.println("Product 7 - Tax % :");
        double p7TaxPct = Double.parseDouble(sc.nextLine());

        double p1Amount = p1Qty * p1Rate;
        double p1Tax = p1Amount * p1TaxPct / 100.0;
        double p1LineTotal = p1Amount + p1Tax;

        double p2Amount = p2Qty * p2Rate;
        double p2Tax = p2Amount * p2TaxPct / 100.0;
        double p2LineTotal = p2Amount + p2Tax;

        double p3Amount = p3Qty * p3Rate;
        double p3Tax = p3Amount * p3TaxPct / 100.0;
        double p3LineTotal = p3Amount + p3Tax;

        double p4Amount = p4Qty * p4Rate;
        double p4Tax = p4Amount * p4TaxPct / 100.0;
        double p4LineTotal = p4Amount + p4Tax;

        double p5Amount = p5Qty * p5Rate;
        double p5Tax = p5Amount * p5TaxPct / 100.0;
        double p5LineTotal = p5Amount + p5Tax;

        double p6Amount = p6Qty * p6Rate;
        double p6Tax = p6Amount * p6TaxPct / 100.0;
        double p6LineTotal = p6Amount + p6Tax;

        double p7Amount = p7Qty * p7Rate;
        double p7Tax = p7Amount * p7TaxPct / 100.0;
        double p7LineTotal = p7Amount + p7Tax;

        // totals
        double total = p1LineTotal + p2LineTotal + p3LineTotal + p4LineTotal + p5LineTotal + p6LineTotal + p7LineTotal;
        double discount = total * (discountPercent / 100.0); // convert percent to decimal

        double grandTotal = total - discount;

        System.out.println();
        System.out.println("================================ INVOICE ================================");
        System.out.println();

        System.out.println("Bill To:");
        System.out.println(billName);
        System.out.println(billAddr);
        System.out.println("GSTIN: " + billGstin);
        System.out.println("Contact: " + billContact);
        System.out.println("Email: " + billEmail);

        System.out.println();
        System.out.println("Ship To:");
        System.out.println(shipName);
        System.out.println(shipAddr);
        System.out.println("GSTIN: " + shipGstin);
        System.out.println("Contact: " + shipContact);
        System.out.println("Email: " + shipEmail);

        System.out.println();
        System.out.println("Payment Date: 7 days from date of delivery");
        System.out.println("Payment Terms: 100% against invoice");

        System.out.println("----------------------------------------------------------------------------");
        System.out.println("S.No  ProductCode   ProductName        HSN      Qty   Units   Rate   Tax   Amount");
        System.out.println("----------------------------------------------------------------------------");

        System.out.println("1     " + p1Code + "           " + p1Name + "      " + p1Hsn +
                "   " + p1Qty + "    " + p1Units + "    " + p1Rate +
                "    " + p1TaxPct + "%    " + p1LineTotal);

        System.out.println("2     " + p2Code + "           " + p2Name + "      " + p2Hsn +
                "   " + p2Qty + "    " + p2Units + "    " + p2Rate +
                "    " + p2TaxPct + "%    " + p2LineTotal);

        System.out.println("3     " + p3Code + "           " + p3Name + "      " + p3Hsn +
                "   " + p3Qty + "    " + p3Units + "    " + p3Rate +
                "    " + p3TaxPct + "%    " + p3LineTotal);

        System.out.println("4     " + p4Code + "           " + p4Name + "      " + p4Hsn +
                "   " + p4Qty + "    " + p4Units + "    " + p4Rate +
                "    " + p4TaxPct + "%    " + p4LineTotal);

        System.out.println("5     " + p5Code + "           " + p5Name + "      " + p5Hsn +
                "   " + p5Qty + "    " + p5Units + "    " + p5Rate +
                "    " + p5TaxPct + "%    " + p5LineTotal);

        System.out.println("6     " + p6Code + "           " + p6Name + "      " + p6Hsn +
                "   " + p6Qty + "    " + p6Units + "    " + p6Rate +
                "    " + p6TaxPct + "%    " + p6LineTotal);

        System.out.println("7     " + p7Code + "           " + p7Name + "      " + p7Hsn +
                "   " + p7Qty + "    " + p7Units + "    " + p7Rate +
                "    " + p7TaxPct + "%    " + p7LineTotal);

        System.out.println("----------------------------------------------------------------------------");

        System.out.println("Total: " + total);
        System.out.println("Discount (" + discountPercent + "%): " + discount);
        System.out.println("Grand Total: " + grandTotal);

        System.out.println("----------------------------------------------------------------------------");
    }
}

