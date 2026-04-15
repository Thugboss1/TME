// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.sigil;

import java.util.function.Consumer;
import arcaratus.bloodarsenal.client.mesh.CustomMeshDefinitionActivatable;
import java.util.Locale;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.core.data.Binding;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.BloodArsenal;
import WayofTime.bloodmagic.client.IMeshProvider;
import WayofTime.bloodmagic.item.sigil.ItemSigilToggleable;

public class ItemSigilBaseToggleable extends ItemSigilToggleable implements IMeshProvider
{
    protected final String tooltipBase;
    private final String name;
    
    public ItemSigilBaseToggleable(final String name, final int lpUsed) {
        super(lpUsed);
        this.func_77655_b("bloodarsenal.sigil." + name);
        this.setRegistryName("sigil_" + name);
        this.func_77637_a(BloodArsenal.TAB_BLOOD_ARSENAL);
        this.name = name;
        this.tooltipBase = "tooltip.bloodarsenal.sigil." + name + ".";
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        super.func_77624_a(stack, world, (List)tooltip, flag);
        if (!stack.func_77942_o()) {
            return;
        }
        tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic." + (this.getActivated(stack) ? "activated" : "deactivated"), new Object[0]));
        final Binding binding = this.getBinding(stack);
        if (binding != null) {
            tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.currentOwner", new Object[] { binding.getOwnerName() }));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public ItemMeshDefinition getMeshDefinition() {
        return (ItemMeshDefinition)new CustomMeshDefinitionActivatable("sigil_" + this.name.toLowerCase(Locale.ROOT));
    }
    
    public void gatherVariants(final Consumer<String> variants) {
        variants.accept("active=false");
        variants.accept("active=true");
    }
}
