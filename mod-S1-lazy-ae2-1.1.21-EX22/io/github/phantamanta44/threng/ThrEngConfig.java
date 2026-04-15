// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng;

import net.minecraftforge.common.config.Config;

@Config(modid = "threng", name = "lazy_ae2")
public class ThrEngConfig
{
    public static final ProcessingConfig processing;
    public static final NetworkDeviceConfig networkDevices;
    public static final MassAssemblerConfig massAssembler;
    
    static {
        processing = new ProcessingConfig();
        networkDevices = new NetworkDeviceConfig();
        massAssembler = new MassAssemblerConfig();
    }
    
    public static class ProcessingConfig
    {
        @Config.Comment({ "The size of the fluix aggregator's energy buffer." })
        @Config.RangeInt(min = 1)
        @Config.RequiresWorldRestart
        public int aggregatorEnergyBuffer;
        @Config.Comment({ "The base energy cost for each fluix aggregation operation performed." })
        @Config.RangeInt(min = 1)
        @Config.RequiresWorldRestart
        public int aggregatorEnergyCostBase;
        @Config.Comment({ "The additional energy cost for fluix aggregation incurred by each acceleration card." })
        @Config.RangeInt(min = 0)
        @Config.RequiresWorldRestart
        public int aggregatorEnergyCostUpgrade;
        @Config.Comment({ "The base number of ticks needed to complete one fluix aggregation operation." })
        @Config.RangeInt(min = 1)
        @Config.RequiresWorldRestart
        public int aggregatorWorkTicksBase;
        @Config.Comment({ "The number of ticks by which each acceleration card hastens a fluix aggregation operation." })
        @Config.RangeInt(min = 1)
        @Config.RequiresWorldRestart
        public int aggregatorWorkTicksUpgrade;
        @Config.Comment({ "The size of the pulse centrifuge's energy buffer." })
        @Config.RangeInt(min = 1)
        @Config.RequiresWorldRestart
        public int centrifugeEnergyBuffer;
        @Config.Comment({ "The base energy cost for each centrifuging operation performed." })
        @Config.RangeInt(min = 1)
        @Config.RequiresWorldRestart
        public int centrifugeEnergyCostBase;
        @Config.Comment({ "The additional energy cost for centrifuging incurred by each acceleration card." })
        @Config.RangeInt(min = 0)
        @Config.RequiresWorldRestart
        public int centrifugeEnergyCostUpgrade;
        @Config.Comment({ "The base number of ticks needed to complete one centrifuging operation." })
        @Config.RangeInt(min = 1)
        @Config.RequiresWorldRestart
        public int centrifugeWorkTicksBase;
        @Config.Comment({ "The number of ticks by which each acceleration card hastens a centrifuging operation." })
        @Config.RangeInt(min = 1)
        @Config.RequiresWorldRestart
        public int centrifugeWorkTicksUpgrade;
        @Config.Comment({ "The size of the circuit etcher's energy buffer." })
        @Config.RangeInt(min = 1)
        @Config.RequiresWorldRestart
        public int etcherEnergyBuffer;
        @Config.Comment({ "The base energy cost for each circuit etching operation performed." })
        @Config.RangeInt(min = 1)
        @Config.RequiresWorldRestart
        public int etcherEnergyCostBase;
        @Config.Comment({ "The additional energy cost for circuit etching incurred by each acceleration card." })
        @Config.RangeInt(min = 0)
        @Config.RequiresWorldRestart
        public int etcherEnergyCostUpgrade;
        @Config.Comment({ "The base number of ticks needed to complete one circuit etching operation." })
        @Config.RangeInt(min = 1)
        @Config.RequiresWorldRestart
        public int etcherWorkTicksBase;
        @Config.Comment({ "The number of ticks by which each acceleration card hastens a circuit etching operation." })
        @Config.RangeInt(min = 1)
        @Config.RequiresWorldRestart
        public int etcherWorkTicksUpgrade;
        @Config.Comment({ "The size of the crystal energizer's energy buffer." })
        @Config.RangeInt(min = 1)
        @Config.RequiresWorldRestart
        public int energizerEnergyBuffer;
        @Config.Comment({ "The additional energy cost for crystal energization incurred by each acceleration card." })
        @Config.RangeInt(min = 0)
        @Config.RequiresWorldRestart
        public int energizerEnergyCostUpgrade;
        @Config.Comment({ "The base number of ticks needed to complete one crystal energization operation." })
        @Config.RangeInt(min = 1)
        @Config.RequiresWorldRestart
        public int energizerWorkTicksBase;
        @Config.Comment({ "The number of ticks by which each acceleration card hastens a crystal energization operation." })
        @Config.RangeInt(min = 1)
        @Config.RequiresWorldRestart
        public int energizerWorkTicksUpgrade;
        
        public ProcessingConfig() {
            this.aggregatorEnergyBuffer = 100000;
            this.aggregatorEnergyCostBase = 8100;
            this.aggregatorEnergyCostUpgrade = 863;
            this.aggregatorWorkTicksBase = 150;
            this.aggregatorWorkTicksUpgrade = 18;
            this.centrifugeEnergyBuffer = 100000;
            this.centrifugeEnergyCostBase = 8100;
            this.centrifugeEnergyCostUpgrade = 863;
            this.centrifugeWorkTicksBase = 150;
            this.centrifugeWorkTicksUpgrade = 18;
            this.etcherEnergyBuffer = 100000;
            this.etcherEnergyCostBase = 8100;
            this.etcherEnergyCostUpgrade = 863;
            this.etcherWorkTicksBase = 150;
            this.etcherWorkTicksUpgrade = 18;
            this.energizerEnergyBuffer = 100000;
            this.energizerEnergyCostUpgrade = 1625;
            this.energizerWorkTicksBase = 150;
            this.energizerWorkTicksUpgrade = 18;
        }
    }
    
    public static class NetworkDeviceConfig
    {
        @Config.Comment({ "The idle power consumption of the preemptive assembly unit." })
        @Config.RangeDouble(min = 0.0)
        @Config.RequiresWorldRestart
        public double fastCrafterIdlePower;
        @Config.Comment({ "The idle power consumption of the level maintainer." })
        @Config.RangeDouble(min = 0.0)
        @Config.RequiresWorldRestart
        public double levelMaintainerIdlePower;
        @Config.Comment({ "The interval between work ticks for the level maintainer while active.", "Setting this too low may cause lag!" })
        @Config.RangeInt(min = 0)
        @Config.RequiresWorldRestart
        public int levelMaintainerSleepActive;
        @Config.Comment({ "The interval between work ticks for the level maintainer while not active.", "Setting this too low may cause lag!" })
        @Config.RangeInt(min = 0)
        @Config.RequiresWorldRestart
        public int levelMaintainerSleepPassive;
        
        public NetworkDeviceConfig() {
            this.fastCrafterIdlePower = 6.0;
            this.levelMaintainerIdlePower = 3.0;
            this.levelMaintainerSleepActive = 16;
            this.levelMaintainerSleepPassive = 64;
        }
    }
    
    public static class MassAssemblerConfig
    {
        @Config.Comment({ "The idle power consumption of the mass assembly chamber." })
        @Config.RangeDouble(min = 0.0)
        @Config.RequiresWorldRestart
        public double idlePower;
        @Config.Comment({ "The size of the mass assembler's crafting job queue.", "Some crafting job data may be lost if this is decreased!" })
        @Config.RangeInt(min = 1)
        @Config.RequiresWorldRestart
        public int jobQueueSize;
        @Config.Comment({ "The amount of work needed to complete one crafting job." })
        @Config.RangeInt(min = 1)
        @Config.RequiresWorldRestart
        public int workPerJob;
        @Config.Comment({ "The base amount of energy consumed to perform one unit of work." })
        @Config.RangeDouble(min = 0.0)
        @Config.RequiresWorldRestart
        public double energyPerWorkBase;
        @Config.Comment({ "The additional energy consumed per unit of work for each installed coprocessor." })
        @Config.RangeDouble(min = 0.0)
        @Config.RequiresWorldRestart
        public double energyPerWorkUpgrade;
        @Config.Comment({ "The base amount of work performed per tick.", "If set to zero, the mass assembler will not do any work without a coprocessor installed." })
        @Config.RangeInt(min = 0)
        @Config.RequiresWorldRestart
        public int workPerTickBase;
        @Config.Comment({ "The additional work performed per tick for each installed coprocessor." })
        @Config.RangeInt(min = 1)
        @Config.RequiresWorldRestart
        public int workPerTickUpgrade;
        
        public MassAssemblerConfig() {
            this.idlePower = 3.0;
            this.jobQueueSize = 64;
            this.workPerJob = 16;
            this.energyPerWorkBase = 16.0;
            this.energyPerWorkUpgrade = 1.0;
            this.workPerTickBase = 1;
            this.workPerTickUpgrade = 3;
        }
    }
}
