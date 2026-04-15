// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics;

import thaumicenergistics.lang.ThELang;
import thaumicenergistics.config.ThEConfig;
import thaumicenergistics.upgrade.ThEUpgrades;
import thaumicenergistics.init.ThEBlocks;
import thaumicenergistics.init.ThEItems;
import thaumicenergistics.api.IThELang;
import thaumicenergistics.api.IThEConfig;
import thaumicenergistics.api.IThEUpgrades;
import thaumicenergistics.api.IThEBlocks;
import thaumicenergistics.api.IThEItems;
import thaumicenergistics.api.IThEApi;

public class ThaumicEnergisticsApi implements IThEApi
{
    private static IThEApi INSTANCE;
    private IThEItems items;
    private IThEBlocks blocks;
    private IThEUpgrades upgrades;
    private IThEConfig config;
    private IThELang lang;
    
    private ThaumicEnergisticsApi() {
        this.items = new ThEItems();
        this.blocks = new ThEBlocks();
        this.upgrades = new ThEUpgrades(this.items());
        this.config = new ThEConfig();
        this.lang = new ThELang();
    }
    
    public static IThEApi instance() {
        if (ThaumicEnergisticsApi.INSTANCE == null) {
            ThaumicEnergisticsApi.INSTANCE = new ThaumicEnergisticsApi();
        }
        return ThaumicEnergisticsApi.INSTANCE;
    }
    
    @Override
    public IThEItems items() {
        return this.items;
    }
    
    @Override
    public IThEBlocks blocks() {
        return this.blocks;
    }
    
    @Override
    public IThEUpgrades upgrades() {
        return this.upgrades;
    }
    
    @Override
    public IThEConfig config() {
        return this.config;
    }
    
    @Override
    public IThELang lang() {
        return this.lang;
    }
}
