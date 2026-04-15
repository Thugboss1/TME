// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.world;

import net.minecraft.world.storage.WorldInfo;
import crafttweaker.api.world.IWorldInfo;

public class MCWorldInfo implements IWorldInfo
{
    private final WorldInfo info;
    
    public MCWorldInfo(final WorldInfo info) {
        this.info = info;
    }
    
    @Override
    public boolean isCommandsAllowed() {
        return this.info.func_76086_u();
    }
    
    @Override
    public double getBorderCenterX() {
        return this.info.func_176120_C();
    }
    
    @Override
    public double getBorderCenterZ() {
        return this.info.func_176126_D();
    }
    
    @Override
    public double getBorderDamagePerBlock() {
        return this.info.func_176140_I();
    }
    
    @Override
    public double getBoderLerpTarget() {
        return this.info.func_176132_G();
    }
    
    @Override
    public long getBoderLerpTime() {
        return this.info.func_176134_F();
    }
    
    @Override
    public double getBorderSafeZone() {
        return this.info.func_176138_H();
    }
    
    @Override
    public double getBorderSize() {
        return this.info.func_176137_E();
    }
    
    @Override
    public int getBorderWarningDistance() {
        return this.info.func_176131_J();
    }
    
    @Override
    public int getBorderWarningTime() {
        return this.info.func_176139_K();
    }
    
    @Override
    public double getCleanWeatherTime() {
        return this.info.func_176133_A();
    }
    
    @Override
    public String getDifficulty() {
        return this.info.func_176130_y().toString();
    }
    
    @Override
    public String getGeneratorOptions() {
        return this.info.func_82571_y();
    }
    
    @Override
    public long getLastTimePlayed() {
        return this.info.func_76057_l();
    }
    
    @Override
    public int getRainTime() {
        return this.info.func_76083_p();
    }
    
    @Override
    public int getSaveVersion() {
        return this.info.func_76088_k();
    }
    
    @Override
    public long getSeed() {
        return this.info.func_76063_b();
    }
    
    @Override
    public int getSpawnX() {
        return this.info.func_76079_c();
    }
    
    @Override
    public int getSpawnY() {
        return this.info.func_76075_d();
    }
    
    @Override
    public int getSpawnZ() {
        return this.info.func_76074_e();
    }
    
    @Override
    public int getThunderTime() {
        return this.info.func_76071_n();
    }
    
    @Override
    public int getVersionId() {
        return this.info.func_186344_K();
    }
    
    @Override
    public String getVersionName() {
        return this.info.func_186346_M();
    }
    
    @Override
    public String getWorldName() {
        return this.info.func_76065_j();
    }
    
    @Override
    public long getWorldTotalTime() {
        return this.info.func_82573_f();
    }
    
    @Override
    public boolean isDifficultyLocked() {
        return this.info.func_176123_z();
    }
    
    @Override
    public boolean isHardcoreModeEnabled() {
        return this.info.func_76093_s();
    }
    
    @Override
    public boolean isInitialized() {
        return this.info.func_76070_v();
    }
    
    @Override
    public boolean isMapFeaturesEnabled() {
        return this.info.func_76089_r();
    }
    
    @Override
    public boolean isThundering() {
        return this.info.func_76061_m();
    }
    
    @Override
    public boolean isVersionSnapshot() {
        return this.info.func_186343_L();
    }
    
    @Override
    public Object getInternal() {
        return this.info;
    }
}
