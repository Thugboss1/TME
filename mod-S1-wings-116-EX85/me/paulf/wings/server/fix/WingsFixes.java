// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.fix;

import net.minecraft.util.datafix.DataFixesManager;
import net.minecraft.util.datafix.IDataFixer;
import net.minecraftforge.common.util.ModFixs;
import net.minecraft.util.datafix.IFixType;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.datafix.IFixableData;
import net.minecraft.util.datafix.FixTypes;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.function.Consumer;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "wings")
public final class WingsFixes
{
    private static final int DATA_VERSION = 1;
    private static final String WINGS = "wings:wings";
    private static final ResourceLocation WINGS_KEY;
    
    private WingsFixes() {
    }
    
    @SubscribeEvent
    public static void onMissingMappings(final RegistryEvent.MissingMappings<Item> event) {
        event.getMappings().stream().filter(mapping -> WingsFixes.WINGS_KEY.equals((Object)mapping.key)).forEach(RegistryEvent.MissingMappings.Mapping::ignore);
    }
    
    public static void register() {
        FMLCommonHandler.instance().getDataFixer().func_188258_a(FixTypes.PLAYER, (fixer, compound, version) -> {
            if (compound.func_150297_b("ForgeCaps", 10)) {
                final NBTTagCompound caps = compound.func_74775_l("ForgeCaps");
                if (caps.func_150297_b("baubles:container", 10)) {
                    DataFixesManager.func_188278_b(fixer, caps.func_74775_l("baubles:container"), version, "Items");
                }
            }
            return compound;
        });
        final ModFixs fixer = FMLCommonHandler.instance().getDataFixer().init("wings", 1);
        fixer.registerFix((IFixType)FixTypes.ITEM_INSTANCE, (IFixableData)new IFixableData() {
            private final String[] lookup = { "wings:angel_wings", "wings:slime_wings", "wings:blue_butterfly_wings", "wings:monarch_butterfly_wings", "wings:fire_wings", "wings:bat_wings", "wings:fairy_wings", "wings:evil_wings", "wings:dragon_wings" };
            
            public int func_188216_a() {
                return 1;
            }
            
            public NBTTagCompound func_188217_a(final NBTTagCompound compound) {
                if (compound.func_150297_b("id", 8) && "wings:wings".equals(compound.func_74779_i("id"))) {
                    final int damage = compound.func_74765_d("Damage");
                    compound.func_74778_a("id", this.lookup[(damage >= 0 && damage < this.lookup.length) ? damage : 0]);
                    compound.func_74777_a("Damage", (short)0);
                }
                return compound;
            }
        });
    }
    
    static {
        WINGS_KEY = new ResourceLocation("wings:wings");
    }
}
