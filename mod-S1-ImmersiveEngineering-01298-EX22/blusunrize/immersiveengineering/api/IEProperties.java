// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api;

import java.util.Set;
import com.google.common.base.Optional;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import net.minecraft.block.properties.PropertyHelper;
import com.google.common.base.Predicate;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import java.util.HashMap;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.properties.PropertyDirection;

public class IEProperties
{
    public static final PropertyDirection FACING_ALL;
    public static final PropertyDirection FACING_HORIZONTAL;
    public static final PropertyBoolInverted MULTIBLOCKSLAVE;
    public static final PropertyBoolInverted DYNAMICRENDER;
    public static final PropertySet CONNECTIONS;
    public static final ProperySideConfig[] SIDECONFIG;
    public static final PropertyBoolInverted[] SIDECONNECTION;
    public static final PropertyBoolInverted[] BOOLEANS;
    public static final PropertyInteger INT_4;
    public static final PropertyInteger INT_16;
    public static final IUnlistedProperty<HashMap> OBJ_TEXTURE_REMAP;
    public static final IUnlistedProperty<TileEntity> TILEENTITY_PASSTHROUGH;
    
    static {
        FACING_ALL = PropertyDirection.func_177714_a("facing");
        FACING_HORIZONTAL = PropertyDirection.func_177712_a("facing", (Predicate)EnumFacing.Plane.HORIZONTAL);
        MULTIBLOCKSLAVE = PropertyBoolInverted.create("_0multiblockslave");
        DYNAMICRENDER = PropertyBoolInverted.create("_1dynamicrender");
        CONNECTIONS = new PropertySet("conns");
        SIDECONFIG = new ProperySideConfig[] { new ProperySideConfig("sideconfig_down"), new ProperySideConfig("sideconfig_up"), new ProperySideConfig("sideconfig_north"), new ProperySideConfig("sideconfig_south"), new ProperySideConfig("sideconfig_west"), new ProperySideConfig("sideconfig_east") };
        SIDECONNECTION = new PropertyBoolInverted[] { PropertyBoolInverted.create("sideconnection_down"), PropertyBoolInverted.create("sideconnection_up"), PropertyBoolInverted.create("sideconnection_north"), PropertyBoolInverted.create("sideconnection_south"), PropertyBoolInverted.create("sideconnection_west"), PropertyBoolInverted.create("sideconnection_east") };
        BOOLEANS = new PropertyBoolInverted[] { PropertyBoolInverted.create("boolean0"), PropertyBoolInverted.create("boolean1"), PropertyBoolInverted.create("boolean2") };
        INT_4 = PropertyInteger.func_177719_a("int_4", 0, 3);
        INT_16 = PropertyInteger.func_177719_a("int_16", 0, 15);
        OBJ_TEXTURE_REMAP = (IUnlistedProperty)new IUnlistedProperty<HashMap>() {
            public String getName() {
                return "obj_texture_remap";
            }
            
            public boolean isValid(final HashMap value) {
                return true;
            }
            
            public Class<HashMap> getType() {
                return HashMap.class;
            }
            
            public String valueToString(final HashMap value) {
                return value.toString();
            }
        };
        TILEENTITY_PASSTHROUGH = (IUnlistedProperty)new IUnlistedProperty<TileEntity>() {
            public String getName() {
                return "tileentity_passthrough";
            }
            
            public boolean isValid(final TileEntity value) {
                return true;
            }
            
            public Class<TileEntity> getType() {
                return TileEntity.class;
            }
            
            public String valueToString(final TileEntity value) {
                return value.toString();
            }
        };
    }
    
    public static class ProperySideConfig implements IUnlistedProperty<IEEnums.SideConfig>
    {
        final String name;
        
        public ProperySideConfig(final String name) {
            this.name = name;
        }
        
        public String getName() {
            return this.name;
        }
        
        public boolean isValid(final IEEnums.SideConfig value) {
            return true;
        }
        
        public Class<IEEnums.SideConfig> getType() {
            return IEEnums.SideConfig.class;
        }
        
        public String valueToString(final IEEnums.SideConfig value) {
            return value.toString();
        }
    }
    
    public static class PropertyBoolInverted extends PropertyHelper<Boolean>
    {
        private static final ImmutableList<Boolean> ALLOWED_VALUES;
        
        protected PropertyBoolInverted(final String name) {
            super(name, (Class)Boolean.class);
        }
        
        public Collection<Boolean> func_177700_c() {
            return (Collection<Boolean>)PropertyBoolInverted.ALLOWED_VALUES;
        }
        
        public Optional<Boolean> func_185929_b(final String value) {
            return (Optional<Boolean>)Optional.of((Object)Boolean.parseBoolean(value));
        }
        
        public static PropertyBoolInverted create(final String name) {
            return new PropertyBoolInverted(name);
        }
        
        public String getName(final Boolean value) {
            return value.toString();
        }
        
        static {
            ALLOWED_VALUES = ImmutableList.of((Object)false, (Object)true);
        }
    }
    
    public static class PropertySet implements IUnlistedProperty<Set>
    {
        String name;
        
        public PropertySet(final String n) {
            this.name = n;
        }
        
        public String getName() {
            return this.name;
        }
        
        public boolean isValid(final Set value) {
            return value != null;
        }
        
        public Class<Set> getType() {
            return Set.class;
        }
        
        public String valueToString(final Set value) {
            return value.toString();
        }
    }
}
