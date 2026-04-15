// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config;

import scala.collection.Seq;
import scala.Predef$;
import net.bdew.gendustry.Gendustry$;
import net.bdew.gendustry.items.covers.ErrorSensorCover$;
import net.bdew.gendustry.items.HiveSpawnDebugger$;
import scala.runtime.BoxedUnit;
import net.bdew.gendustry.items.PollenKit$;
import net.bdew.gendustry.compat.ForestryHelper$;
import net.bdew.gendustry.custom.CustomHoneyDrop$;
import net.bdew.gendustry.custom.CustomHoneyComb$;
import net.bdew.gendustry.items.IndustrialScoop$;
import net.bdew.gendustry.items.IndustrialGrafter$;
import net.bdew.gendustry.machines.apiary.upgrades.ItemApiaryUpgrade$;
import net.bdew.gendustry.items.GeneTemplate$;
import net.minecraft.item.Item;
import net.bdew.gendustry.items.GeneSample$;
import net.minecraft.creativetab.CreativeTabs;
import net.bdew.gendustry.misc.GendustryCreativeTabs$;
import net.bdew.gendustry.items.covers.ImportCover$;
import net.bdew.gendustry.items.covers.EjectCover$;
import net.bdew.lib.items.BaseItem;
import net.bdew.lib.config.ItemManager;

public final class Items$ extends ItemManager
{
    public static final Items$ MODULE$;
    private final BaseItem labware;
    private final BaseItem waste;
    private final BaseItem geneSampleBlank;
    private final BaseItem mutagenTank;
    private final BaseItem beeReceptacle;
    private final BaseItem powerModule;
    private final BaseItem geneticsProcessor;
    private final BaseItem environmentProcessor;
    private final BaseItem upgradeFrame;
    private final BaseItem climateModule;
    private final EjectCover$ coverEject;
    private final ImportCover$ coverImport;
    
    static {
        new Items$();
    }
    
    public BaseItem labware() {
        return this.labware;
    }
    
    public BaseItem waste() {
        return this.waste;
    }
    
    public BaseItem geneSampleBlank() {
        return this.geneSampleBlank;
    }
    
    public BaseItem mutagenTank() {
        return this.mutagenTank;
    }
    
    public BaseItem beeReceptacle() {
        return this.beeReceptacle;
    }
    
    public BaseItem powerModule() {
        return this.powerModule;
    }
    
    public BaseItem geneticsProcessor() {
        return this.geneticsProcessor;
    }
    
    public BaseItem environmentProcessor() {
        return this.environmentProcessor;
    }
    
    public BaseItem upgradeFrame() {
        return this.upgradeFrame;
    }
    
    public BaseItem climateModule() {
        return this.climateModule;
    }
    
    public EjectCover$ coverEject() {
        return this.coverEject;
    }
    
    public ImportCover$ coverImport() {
        return this.coverImport;
    }
    
    private Items$() {
        super((CreativeTabs)GendustryCreativeTabs$.MODULE$.main());
        MODULE$ = this;
        this.labware = this.regSimpleItem("labware");
        this.waste = this.regSimpleItem("waste");
        this.geneSampleBlank = this.regSimpleItem("gene_sample_blank");
        this.regItem((Item)GeneSample$.MODULE$).func_77637_a((CreativeTabs)GendustryCreativeTabs$.MODULE$.samples());
        this.regItem((Item)GeneTemplate$.MODULE$).func_77637_a((CreativeTabs)GendustryCreativeTabs$.MODULE$.templates());
        this.regItem((Item)ItemApiaryUpgrade$.MODULE$);
        this.regItem((Item)IndustrialGrafter$.MODULE$);
        this.regItem((Item)IndustrialScoop$.MODULE$);
        this.regItem((Item)CustomHoneyComb$.MODULE$);
        this.regItem((Item)CustomHoneyDrop$.MODULE$);
        this.mutagenTank = this.regSimpleItem("mutagen_tank");
        this.beeReceptacle = this.regSimpleItem("bee_receptacle");
        this.powerModule = this.regSimpleItem("power_module");
        this.geneticsProcessor = this.regSimpleItem("genetics_processor");
        this.environmentProcessor = this.regSimpleItem("env_processor");
        this.upgradeFrame = this.regSimpleItem("upgrade_frame");
        this.climateModule = this.regSimpleItem("climate_module");
        if (ForestryHelper$.MODULE$.haveRoot("Trees")) {
            this.regItem((Item)PollenKit$.MODULE$);
        }
        else {
            final BoxedUnit unit = BoxedUnit.UNIT;
        }
        if (ForestryHelper$.MODULE$.haveRoot("Bees")) {
            this.regItem((Item)HiveSpawnDebugger$.MODULE$);
        }
        else {
            final BoxedUnit unit2 = BoxedUnit.UNIT;
        }
        this.coverEject = (EjectCover$)this.regItem((Item)EjectCover$.MODULE$);
        this.coverImport = (ImportCover$)this.regItem((Item)ImportCover$.MODULE$);
        this.regItem((Item)ErrorSensorCover$.MODULE$);
        Gendustry$.MODULE$.logInfo("Items loaded", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
    }
}
