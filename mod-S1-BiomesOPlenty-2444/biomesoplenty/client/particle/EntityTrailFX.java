// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.client.particle;

import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.world.World;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.particle.Particle;

public class EntityTrailFX extends Particle
{
    private ResourceLocation trailResource;
    private int particleIndex;
    private double startY;
    
    public EntityTrailFX(final World world, final double x, final double y, final double z, final String trailName) {
        super(world, x, y, z);
        this.trailResource = new ResourceLocation("biomesoplenty:textures/particles/" + trailName + ".png");
        final double field_187129_i = 0.0;
        this.field_187131_k = field_187129_i;
        this.field_187130_j = field_187129_i;
        this.field_187129_i = field_187129_i;
        this.field_70547_e = 550;
        this.particleIndex = this.field_187136_p.nextInt(4);
        this.startY = y;
    }
    
    public void func_180434_a(final BufferBuilder builder, final Entity entity, final float partialTicks, final float rotX, final float rotXZ, final float rotZ, final float rotYZ, final float rotXY) {
        FMLClientHandler.instance().getClient().field_71446_o.func_110577_a(this.trailResource);
        final float minU = this.particleIndex % 2 * 0.5f;
        final float maxU = minU + 0.5f;
        final float minV = this.particleIndex / 2 * 0.5f;
        final float maxV = minV + 0.5f;
        final float alpha = 1.0f - Math.min(1.0f, 2.0f * this.field_70546_d / this.field_70547_e);
        final float width = 0.15f;
        final float x = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) - EntityTrailFX.field_70556_an);
        final float y = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) - EntityTrailFX.field_70554_ao);
        final float z = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) - EntityTrailFX.field_70555_ap);
        final int i = this.func_189214_a(partialTicks);
        final int j = i >> 16 & 0xFFFF;
        final int k = i & 0xFFFF;
        builder.func_181662_b((double)(x - width), (double)y, (double)(z + width)).func_187315_a((double)minU, (double)maxV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, alpha).func_187314_a(j, k).func_181675_d();
        builder.func_181662_b((double)(x + width), (double)y, (double)(z + width)).func_187315_a((double)minU, (double)minV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, alpha).func_187314_a(j, k).func_181675_d();
        builder.func_181662_b((double)(x + width), (double)y, (double)(z - width)).func_187315_a((double)maxU, (double)minV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, alpha).func_187314_a(j, k).func_181675_d();
        builder.func_181662_b((double)(x - width), (double)y, (double)(z - width)).func_187315_a((double)maxU, (double)maxV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, alpha).func_187314_a(j, k).func_181675_d();
    }
    
    public int func_70537_b() {
        return 2;
    }
    
    public void func_189213_a() {
        super.func_189213_a();
        this.field_187127_g = this.startY - 0.01 * (this.field_70546_d / (float)this.field_70547_e);
        this.field_187124_d = this.field_187127_g;
    }
}
