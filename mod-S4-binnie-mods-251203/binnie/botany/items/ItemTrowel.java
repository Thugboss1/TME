// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.items;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import binnie.botany.api.gardening.EnumAcidity;
import binnie.botany.api.gardening.EnumMoisture;
import binnie.botany.api.gardening.IGardeningManager;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import binnie.botany.api.gardening.EnumSoilType;
import binnie.botany.core.BotanyCore;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.init.Blocks;
import binnie.botany.modules.ModuleFlowers;
import forestry.api.core.ForestryAPI;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.ItemMeshDefinition;
import forestry.api.core.IModelManager;
import binnie.botany.CreativeTabBotany;
import forestry.api.core.IItemModelRegister;
import net.minecraft.item.Item;

public class ItemTrowel extends Item implements IItemModelRegister
{
    protected final Item.ToolMaterial theToolMaterial;
    protected final String modelName;
    
    public ItemTrowel(final Item.ToolMaterial toolMaterial, final String materialName) {
        this.theToolMaterial = toolMaterial;
        this.func_77625_d(1);
        this.func_77656_e(toolMaterial.func_77997_a());
        this.func_77637_a(CreativeTabBotany.INSTANCE);
        this.modelName = "trowel_" + materialName;
        this.func_77655_b("botany." + this.modelName);
        this.setRegistryName(this.modelName);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, (ItemMeshDefinition)new ItemTrowelMeshDefinition());
        ModelBakery.registerItemVariants(item, new ResourceLocation[] { new ResourceLocation("botany:tools/" + this.modelName) });
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!player.func_175151_a(pos, facing, stack)) {
            return EnumActionResult.FAIL;
        }
        final Block block = worldIn.func_180495_p(pos).func_177230_c();
        if (facing == EnumFacing.DOWN || (!worldIn.func_175623_d(pos.func_177984_a()) && ForestryAPI.moduleManager.isModuleEnabled("botany", "botany.flowers") && worldIn.func_180495_p(pos.func_177984_a()).func_177230_c() != ModuleFlowers.flower) || (block != Blocks.field_150349_c && block != Blocks.field_150346_d && block != Blocks.field_185774_da)) {
            return EnumActionResult.PASS;
        }
        worldIn.func_184133_a(player, pos, SoundEvents.field_187771_eN, SoundCategory.BLOCKS, 1.0f, 1.0f);
        if (worldIn.field_72995_K) {
            return EnumActionResult.SUCCESS;
        }
        final IGardeningManager gardening = BotanyCore.getGardening();
        final EnumMoisture moisture = gardening.getNaturalMoisture(worldIn, pos);
        final EnumAcidity acidity = gardening.getNaturalPH(worldIn, pos);
        gardening.plantSoil(worldIn, pos, EnumSoilType.SOIL, moisture, acidity);
        stack.func_77972_a(1, (EntityLivingBase)player);
        return EnumActionResult.SUCCESS;
    }
    
    public Multimap<String, AttributeModifier> func_111205_h(final EntityEquipmentSlot equipmentSlot) {
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)super.func_111205_h(equipmentSlot);
        if (equipmentSlot == EntityEquipmentSlot.MAINHAND) {
            multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemTrowel.field_111210_e, "Tool modifier", this.theToolMaterial.func_78000_c() + 0.5, 0));
            multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemTrowel.field_185050_h, "Tool modifier", -1.5, 0));
        }
        return multimap;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_77662_d() {
        return true;
    }
    
    public String getToolMaterialName() {
        return this.theToolMaterial.toString();
    }
    
    @SideOnly(Side.CLIENT)
    private class ItemTrowelMeshDefinition implements ItemMeshDefinition
    {
        public ModelResourceLocation func_178113_a(final ItemStack stack) {
            return new ModelResourceLocation("botany:tools/" + ItemTrowel.this.modelName, "inventory");
        }
    }
}
