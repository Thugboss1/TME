// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.modifiers;

import slimeknights.tconstruct.library.Util;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.item.EntityItem;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraft.util.EnumHand;
import java.util.function.Function;
import slimeknights.tconstruct.library.capability.projectile.ITinkerProjectile;
import slimeknights.tconstruct.library.capability.projectile.CapabilityTinkerProjectile;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import net.minecraft.nbt.NBTTagList;
import slimeknights.tconstruct.library.utils.TagUtil;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.modifiers.IModifier;
import net.minecraftforge.common.MinecraftForge;
import slimeknights.tconstruct.library.modifiers.ModifierAspect;

public class ModBeheading extends ToolModifier
{
    private static String BEHEADING_ID;
    private static String CLEAVER_MODIFIER_ID;
    private static int BEHEADING_COLOR;
    public static ModBeheading CLEAVER_BEHEADING_MOD;
    
    public ModBeheading() {
        this("beheading");
        this.addAspects(ModifierAspect.freeModifier);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    ModBeheading(final String traitBeheading) {
        super(traitBeheading, ModBeheading.BEHEADING_COLOR);
        this.addAspects(new ModifierAspect.LevelAspect(this, 10), new ModifierAspect.DataAspect((T)this));
    }
    
    public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
        final NBTTagCompound tag = TinkerUtil.getModifierTag(rootCompound, ModBeheading.CLEAVER_MODIFIER_ID);
        if (!tag.func_82582_d()) {
            if (!modifierTag.func_74767_n("absorbedCleaver")) {
                final ModifierNBT tag2;
                final ModifierNBT data = tag2 = ModifierNBT.readTag(modifierTag);
                tag2.level += ModifierNBT.readTag(tag).level;
                data.write(modifierTag);
                modifierTag.func_74757_a("absorbedCleaver", true);
            }
            final NBTTagList tagList = TagUtil.getModifiersTagList(rootCompound);
            final int index = TinkerUtil.getIndexInCompoundList(tagList, ModBeheading.CLEAVER_MODIFIER_ID);
            tagList.func_74744_a(index);
            TagUtil.setModifiersTagList(rootCompound, tagList);
        }
    }
    
    private int getBeheadingLevel(final DamageSource source) {
        if (!(source.func_76346_g() instanceof EntityLivingBase)) {
            return 0;
        }
        final ItemStack item = CapabilityTinkerProjectile.getTinkerProjectile(source).map((Function<? super ITinkerProjectile, ? extends ItemStack>)ITinkerProjectile::getItemStack).orElse(((EntityLivingBase)source.func_76346_g()).func_184586_b(EnumHand.MAIN_HAND));
        if (item.func_190926_b()) {
            return 0;
        }
        NBTTagCompound tag = TinkerUtil.getModifierTag(item, this.getIdentifier());
        int level = ModifierNBT.readTag(tag).level;
        if (level == 0) {
            tag = TinkerUtil.getModifierTag(item, ModBeheading.CLEAVER_MODIFIER_ID);
            level = ModifierNBT.readTag(tag).level;
        }
        return level;
    }
    
    @SubscribeEvent
    public void onLivingDrops(final LivingDropsEvent event) {
        final int level = this.getBeheadingLevel(event.getSource());
        if (this.shouldDropHead(level)) {
            final ItemStack head = TinkerRegistry.getHeadDrop(event.getEntityLiving());
            if (!head.func_190926_b() && !this.alreadyContainsDrop(event, head)) {
                final EntityItem entityitem = new EntityItem(event.getEntityLiving().func_130014_f_(), event.getEntityLiving().field_70165_t, event.getEntityLiving().field_70163_u, event.getEntityLiving().field_70161_v, head);
                entityitem.func_174869_p();
                event.getDrops().add(entityitem);
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void playerDrop(final LivingDeathEvent event) {
        final EntityLivingBase entity = event.getEntityLiving();
        if (entity.field_70170_p.func_82736_K().func_82766_b("keepInventory") && entity instanceof EntityPlayerMP) {
            final int level = this.getBeheadingLevel(event.getSource());
            if (this.shouldDropHead(level)) {
                final ItemStack head = TinkerRegistry.getHeadDrop(entity);
                if (!head.func_190926_b()) {
                    ((EntityPlayerMP)entity).func_71019_a(head, true);
                }
            }
        }
    }
    
    private boolean shouldDropHead(final int level) {
        return level > 0 && level > ModBeheading.random.nextInt(10);
    }
    
    private boolean alreadyContainsDrop(final LivingDropsEvent event, final ItemStack head) {
        return !(event.getEntityLiving() instanceof EntityPlayerMP) && event.getDrops().stream().map(EntityItem::func_92059_d).anyMatch(drop -> ItemStack.func_77989_b(drop, head));
    }
    
    static {
        ModBeheading.BEHEADING_ID = "beheading";
        ModBeheading.CLEAVER_MODIFIER_ID = ModBeheading.BEHEADING_ID + "_cleaver";
        ModBeheading.BEHEADING_COLOR = 1070923;
        ModBeheading.CLEAVER_BEHEADING_MOD = new ModBeheadingCleaver();
    }
    
    private static class ModBeheadingCleaver extends ModBeheading
    {
        public ModBeheadingCleaver() {
            super(ModBeheading.CLEAVER_MODIFIER_ID);
        }
        
        @Override
        public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
        }
        
        @Override
        public String getLocalizedDesc() {
            return Util.translate("modifier.%s.desc", ModBeheading.BEHEADING_ID);
        }
        
        @Override
        public String getLocalizedName() {
            return Util.translate("modifier.%s.name", ModBeheading.BEHEADING_ID);
        }
    }
}
