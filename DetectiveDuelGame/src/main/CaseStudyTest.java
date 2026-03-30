package main;

import javax.swing.*;


public class CaseStudyTest extends JFrame{
	private Location loc;
	private int num;
		public CaseStudyTest(Location loc) {
			
			
			setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			CaseStudyPanel panel = new CaseStudyPanel();
			switch (loc) {
			case POWERPLANT:
				num = 1;
				break;
			case RESIDENTIAL_AREA:
				num = 2;
				break;
			case FOREST:
				num = 3;
				break;
			case FACTORY:
				num = 4;
				break;
			case RIVER:
				num = 5;
				break;
			case RECYCLING_FACILITY:
				num = 6;
				break;
			default:
				num=0;
				break;
			}
			
            panel.loadCaseStudy(CaseStudies.getCaseStudy(num));
            setContentPane(panel);
            setSize(1100, 700);
            setLocationRelativeTo(null);
            setVisible(true);
		}
}