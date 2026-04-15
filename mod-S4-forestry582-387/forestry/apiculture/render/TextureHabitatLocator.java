// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.render;

import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.world.World;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

@SideOnly(Side.CLIENT)
public class TextureHabitatLocator extends TextureAtlasSprite
{
    private static TextureHabitatLocator instance;
    @Nullable
    private BlockPos targetBiome;
    private boolean targetBiomeFound;
    private double currentAngle;
    private double angleDelta;
    
    public static TextureHabitatLocator getInstance() {
        return TextureHabitatLocator.instance;
    }
    
    public TextureHabitatLocator(final String iconName) {
        super(iconName);
        TextureHabitatLocator.instance = this;
    }
    
    public void setTargetCoordinates(@Nullable final BlockPos coordinates) {
        this.targetBiome = coordinates;
        this.targetBiomeFound = false;
    }
    
    public void func_94219_l() {
        final Minecraft minecraft = Minecraft.func_71410_x();
        if (minecraft.field_71441_e != null && minecraft.field_71439_g != null) {
            this.updateCompass((World)minecraft.field_71441_e, minecraft.field_71439_g.field_70165_t, minecraft.field_71439_g.field_70161_v, minecraft.field_71439_g.field_70177_z);
        }
        else {
            this.updateCompass(null, 0.0, 0.0, 0.0);
        }
    }
    
    private void updateCompass(@Nullable final World world, final double playerX, final double playerZ, double playerYaw) {
        double targetAngle;
        if (world == null || this.targetBiome == null) {
            targetAngle = Math.random() * 3.141592653589793 * 2.0;
        }
        else {
            final double xPart = this.targetBiome.func_177958_n() - playerX;
            final double zPart = this.targetBiome.func_177952_p() - playerZ;
            if (Math.abs(xPart) + Math.abs(zPart) < 10.0 || this.targetBiomeFound) {
                targetAngle = this.currentAngle + 1.0;
                this.targetBiomeFound = true;
            }
            else {
                playerYaw %= 360.0;
                targetAngle = -((playerYaw - 90.0) * 3.141592653589793 / 180.0 - Math.atan2(zPart, xPart));
            }
        }
        double angleChange;
        for (angleChange = targetAngle - this.currentAngle; angleChange < -3.141592653589793; angleChange += 6.283185307179586) {}
        while (angleChange >= 3.141592653589793) {
            angleChange -= 6.283185307179586;
        }
        if (angleChange < -1.0) {
            angleChange = -1.0;
        }
        if (angleChange > 1.0) {
            angleChange = 1.0;
        }
        this.angleDelta += angleChange * 0.1;
        this.angleDelta *= 0.8;
        this.currentAngle += this.angleDelta;
        int i;
        for (i = (int)((this.currentAngle / 6.283185307179586 + 1.0) * this.field_110976_a.size()) % this.field_110976_a.size(); i < 0; i = (i + this.field_110976_a.size()) % this.field_110976_a.size()) {}
        if (i != this.field_110973_g) {
            this.field_110973_g = i;
            TextureUtil.func_147955_a((int[][])this.field_110976_a.get(this.field_110973_g), this.field_130223_c, this.field_130224_d, this.field_110975_c, this.field_110974_d, false, false);
        }
    }
}
