// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.gui;

import binnie.core.api.gui.IBinnieSprite;
import binnie.core.AbstractMod;
import binnie.core.BinnieCore;
import binnie.core.Binnie;
import binnie.core.resource.BinnieSprite;
import binnie.genetics.api.analyst.IAnalystIcons;

public final class Icons implements IAnalystIcons
{
    private final BinnieSprite iconNight;
    private final BinnieSprite iconDaytime;
    private final BinnieSprite iconAllDay;
    private final BinnieSprite iconRain;
    private final BinnieSprite iconNoRain;
    private final BinnieSprite iconSky;
    private final BinnieSprite iconNoSky;
    private final BinnieSprite iconFire;
    private final BinnieSprite iconNoFire;
    private final BinnieSprite iconAdd;
    private final BinnieSprite iconArrow;
    private final BinnieSprite iconAdd0;
    private final BinnieSprite iconArrow0;
    private final BinnieSprite iconAdd1;
    private final BinnieSprite iconArrow1;
    
    public Icons() {
        this.iconNight = Binnie.RESOURCE.getItemSprite(BinnieCore.getInstance(), "gui/analyst.night");
        this.iconDaytime = Binnie.RESOURCE.getItemSprite(BinnieCore.getInstance(), "gui/analyst.day");
        this.iconAllDay = Binnie.RESOURCE.getItemSprite(BinnieCore.getInstance(), "gui/analyst.allday");
        this.iconRain = Binnie.RESOURCE.getItemSprite(BinnieCore.getInstance(), "gui/analyst.rain");
        this.iconNoRain = Binnie.RESOURCE.getItemSprite(BinnieCore.getInstance(), "gui/analyst.norain");
        this.iconSky = Binnie.RESOURCE.getItemSprite(BinnieCore.getInstance(), "gui/analyst.sky");
        this.iconNoSky = Binnie.RESOURCE.getItemSprite(BinnieCore.getInstance(), "gui/analyst.nosky");
        this.iconFire = Binnie.RESOURCE.getItemSprite(BinnieCore.getInstance(), "gui/analyst.fire");
        this.iconNoFire = Binnie.RESOURCE.getItemSprite(BinnieCore.getInstance(), "gui/analyst.nofire");
        this.iconAdd = Binnie.RESOURCE.getItemSprite(BinnieCore.getInstance(), "gui/analyst.add");
        this.iconArrow = Binnie.RESOURCE.getItemSprite(BinnieCore.getInstance(), "gui/analyst.arrow");
        this.iconAdd0 = Binnie.RESOURCE.getItemSprite(BinnieCore.getInstance(), "gui/analyst.add.0");
        this.iconArrow0 = Binnie.RESOURCE.getItemSprite(BinnieCore.getInstance(), "gui/analyst.arrow.0");
        this.iconAdd1 = Binnie.RESOURCE.getItemSprite(BinnieCore.getInstance(), "gui/analyst.add.1");
        this.iconArrow1 = Binnie.RESOURCE.getItemSprite(BinnieCore.getInstance(), "gui/analyst.arrow.1");
    }
    
    @Override
    public BinnieSprite getIconNight() {
        return this.iconNight;
    }
    
    @Override
    public BinnieSprite getIconDaytime() {
        return this.iconDaytime;
    }
    
    @Override
    public BinnieSprite getIconAllDay() {
        return this.iconAllDay;
    }
    
    @Override
    public BinnieSprite getIconRain() {
        return this.iconRain;
    }
    
    @Override
    public BinnieSprite getIconNoRain() {
        return this.iconNoRain;
    }
    
    @Override
    public BinnieSprite getIconSky() {
        return this.iconSky;
    }
    
    @Override
    public BinnieSprite getIconNoSky() {
        return this.iconNoSky;
    }
    
    @Override
    public BinnieSprite getIconFire() {
        return this.iconFire;
    }
    
    @Override
    public BinnieSprite getIconNoFire() {
        return this.iconNoFire;
    }
    
    @Override
    public BinnieSprite getIconAdd() {
        return this.iconAdd;
    }
    
    @Override
    public BinnieSprite getIconArrow() {
        return this.iconArrow;
    }
    
    @Override
    public BinnieSprite getIconAdd0() {
        return this.iconAdd0;
    }
    
    @Override
    public BinnieSprite getIconArrow0() {
        return this.iconArrow0;
    }
    
    @Override
    public BinnieSprite getIconAdd1() {
        return this.iconAdd1;
    }
    
    @Override
    public BinnieSprite getIconArrow1() {
        return this.iconArrow1;
    }
}
