// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.api.scanning;

import java.util.List;
import net.minecraft.entity.Entity;
import java.util.function.Consumer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.Vec3d;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public interface ScanResultProvider
{
    int getEnergyCost(final EntityPlayer p0, final ItemStack p1);
    
    @SideOnly(Side.CLIENT)
    void initialize(final EntityPlayer p0, final Collection<ItemStack> p1, final Vec3d p2, final float p3, final int p4);
    
    @SideOnly(Side.CLIENT)
    void computeScanResults(final Consumer<ScanResult> p0);
    
    @SideOnly(Side.CLIENT)
    boolean isValid(final ScanResult p0);
    
    @SideOnly(Side.CLIENT)
    void render(final Entity p0, final List<ScanResult> p1, final float p2);
    
    @SideOnly(Side.CLIENT)
    void reset();
}
