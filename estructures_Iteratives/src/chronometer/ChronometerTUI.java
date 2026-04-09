package chronometer;

import java.time.LocalDateTime;

public class ChronometerTUI {

	public static void main(String[] args)  {
		Chronometer ch1 = new Chronometer();
		LocalDateTime inicioManual = JodaDT.parseDDMMYYYYhhmmss("23/02/2026-12:00:00");
        LocalDateTime finManual = JodaDT.parseDDMMYYYYhhmmss("23/02/2026-12:05:30");
       
        System.out.println("Calculando tiempo entre " + JodaDT.formatDDMMYYYYhhmmss(inicioManual) + 
                " y " + JodaDT.formatDDMMYYYYhhmmss(finManual));
        ch1.Start();
        ch1.Stop();
        System.out.println("Resultado: " + ch1.getTimeInterval());
	}

}
