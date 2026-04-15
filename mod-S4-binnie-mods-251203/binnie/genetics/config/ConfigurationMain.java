// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.config;

import binnie.core.util.I18N;
import net.minecraftforge.common.config.Configuration;
import binnie.core.config.ConfigFile;

@ConfigFile(filename = "/config/forestry/genetics/main.conf")
public class ConfigurationMain implements IConfigurable
{
    private static final String MACHINES = "Machines";
    public static int acclimatiserEnergy;
    public static int analyserEnergy;
    public static int analyserTime;
    public static int genepoolEnergy;
    public static int genepoolTime;
    public static int incubatorEnergy;
    public static int inoculatorEnergy;
    public static int inoculatorTime;
    public static int isolatorEnergy;
    public static int isolatorTime;
    public static int polymeriserEnergy;
    public static int polymeriserTime;
    public static int sequencerTimeMultiplier;
    public static int sequencerEnergyMultiplier;
    public static int splicerEnergy;
    public static int splicerTime;
    
    @Override
    public void configure(final Configuration config) {
        config.addCustomCategoryComment("Machines", "Energy and time settings for machines");
        ConfigurationMain.acclimatiserEnergy = config.getInt("acclimatiserEnergy", "Machines", ConfigurationMain.acclimatiserEnergy, 0, 10, I18N.localise("genetics.config.acclimatiser.energy"));
        ConfigurationMain.analyserEnergy = config.getInt("analyserEnergy", "Machines", ConfigurationMain.analyserEnergy, 0, 50000, I18N.localise("genetics.config.analyser.energy"));
        ConfigurationMain.analyserTime = config.getInt("analyserTime", "Machines", ConfigurationMain.analyserTime, 0, 1500, I18N.localise("genetics.config.analyser.time"));
        ConfigurationMain.genepoolEnergy = config.getInt("genepoolEnergy", "Machines", ConfigurationMain.genepoolEnergy, 0, 50000, I18N.localise("genetics.config.genepool.energy"));
        ConfigurationMain.genepoolTime = config.getInt("genepoolTime", "Machines", ConfigurationMain.genepoolTime, 0, 1500, I18N.localise("genetics.config.genepool.time"));
        ConfigurationMain.incubatorEnergy = config.getInt("incubatorEnergy", "Machines", ConfigurationMain.incubatorEnergy, 0, 10, I18N.localise("genetics.config.incubator.energy"));
        ConfigurationMain.inoculatorEnergy = config.getInt("inoculatorEnergy", "Machines", ConfigurationMain.inoculatorEnergy, 0, 100000, I18N.localise("genetics.config.inoculator.energy"));
        ConfigurationMain.inoculatorTime = config.getInt("inoculatorTime", "Machines", ConfigurationMain.inoculatorTime, 0, 20000, I18N.localise("genetics.config.inoculator.time"));
        ConfigurationMain.isolatorEnergy = config.getInt("isolatorEnergy", "Machines", ConfigurationMain.isolatorEnergy, 0, 400000, I18N.localise("genetics.config.isolator.energy"));
        ConfigurationMain.isolatorTime = config.getInt("isolatorTime", "Machines", ConfigurationMain.isolatorTime, 0, 10000, I18N.localise("genetics.config.isolator.time"));
        ConfigurationMain.polymeriserEnergy = config.getInt("polymeriserEnergy", "Machines", ConfigurationMain.polymeriserEnergy, 0, 200000, I18N.localise("genetics.config.polymeriser.energy"));
        ConfigurationMain.polymeriserTime = config.getInt("polymeriserTime", "Machines", ConfigurationMain.polymeriserTime, 0, 5000, I18N.localise("genetics.config.polymeriser.time"));
        ConfigurationMain.sequencerEnergyMultiplier = config.getInt("sequencerEnergyMultiplier", "Machines", ConfigurationMain.sequencerEnergyMultiplier, 0, 40, I18N.localise("genetics.config.sequencer.energy"));
        ConfigurationMain.sequencerTimeMultiplier = config.getInt("sequencerTimeMultiplier", "Machines", ConfigurationMain.sequencerTimeMultiplier, 0, 40000, I18N.localise("genetics.config.sequencer.time"));
        ConfigurationMain.splicerEnergy = config.getInt("splicerEnergy", "Machines", ConfigurationMain.splicerEnergy, 0, 30000000, I18N.localise("genetics.config.splicer.energy"));
        ConfigurationMain.splicerTime = config.getInt("splicerTime", "Machines", ConfigurationMain.splicerTime, 0, 500, I18N.localise("genetics.config.splicer.time"));
    }
    
    static {
        ConfigurationMain.acclimatiserEnergy = 2;
        ConfigurationMain.analyserEnergy = 9000;
        ConfigurationMain.analyserTime = 300;
        ConfigurationMain.genepoolEnergy = 8000;
        ConfigurationMain.genepoolTime = 400;
        ConfigurationMain.incubatorEnergy = 2;
        ConfigurationMain.inoculatorEnergy = 60000;
        ConfigurationMain.inoculatorTime = 12000;
        ConfigurationMain.isolatorEnergy = 192000;
        ConfigurationMain.isolatorTime = 4800;
        ConfigurationMain.polymeriserEnergy = 96000;
        ConfigurationMain.polymeriserTime = 2400;
        ConfigurationMain.sequencerTimeMultiplier = 19200;
        ConfigurationMain.sequencerEnergyMultiplier = 20;
        ConfigurationMain.splicerEnergy = 12000000;
        ConfigurationMain.splicerTime = 1200;
    }
}
