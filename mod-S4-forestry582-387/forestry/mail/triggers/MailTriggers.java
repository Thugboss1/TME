// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.triggers;

import forestry.core.triggers.Trigger;

public class MailTriggers
{
    public static Trigger triggerHasMail;
    public static Trigger lowPaper64;
    public static Trigger lowPaper32;
    public static Trigger lowPostage40;
    public static Trigger lowPostage20;
    public static Trigger lowInput25;
    public static Trigger lowInput10;
    public static Trigger highBuffer75;
    public static Trigger highBuffer90;
    
    public static void initialize() {
        MailTriggers.lowPaper64 = new TriggerLowPaper("mail.lowPaper.64", 64);
        MailTriggers.lowPaper32 = new TriggerLowPaper("mail.lowPaper.32", 32);
        MailTriggers.lowPostage40 = new TriggerLowStamps("mail.lowStamps.40", 40);
        MailTriggers.lowPostage20 = new TriggerLowStamps("mail.lowStamps.20", 20);
        MailTriggers.lowInput25 = new TriggerLowInput("mail.lowInput.25", 0.25f);
        MailTriggers.lowInput10 = new TriggerLowInput("mail.lowInput.10", 0.1f);
        MailTriggers.highBuffer75 = new TriggerBuffer("mail.lowBuffer.75", 0.75f);
        MailTriggers.highBuffer90 = new TriggerBuffer("mail.lowBuffer.90", 0.9f);
    }
}
