// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.sigil;

import java.util.function.Consumer;
import WayofTime.bloodmagic.client.mesh.CustomMeshDefinitionActivatable;
import java.util.Locale;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.client.IMeshProvider;

public class ItemSigilToggleableBase extends ItemSigilToggleable implements IMeshProvider
{
    protected final String tooltipBase;
    private final String name;
    
    public ItemSigilToggleableBase(final String name, final int lpUsed) {
        super(lpUsed);
        this.func_77655_b("bloodmagic.sigil." + name);
        this.func_77637_a(BloodMagic.TAB_BM);
        this.name = name;
        this.tooltipBase = "tooltip.bloodmagic.sigil." + name + ".";
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        super.func_77624_a(stack, world, tooltip, flag);
        if (!stack.func_77942_o()) {
            return;
        }
        tooltip.add(new TextComponentTranslation("tooltip.bloodmagic." + (this.getActivated(stack) ? "activated" : "deactivated"), new Object[0]).func_150254_d());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ItemMeshDefinition getMeshDefinition() {
        return (ItemMeshDefinition)new CustomMeshDefinitionActivatable("sigil_" + this.name.toLowerCase(Locale.ROOT));
    }
    
    @Override
    public void gatherVariants(final Consumer<String> variants) {
        variants.accept("active=false");
        variants.accept("active=true");
    }
}
