package top.ajitech.carpetajiaddition.util;

import top.ajitech.carpetajiaddition.CarpetAjiAdditionMod;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

public final class ResourceLocationUtil {
    private ResourceLocationUtil(){

    }

    public static Identifier getResourceLocation(String name){
        return Identifier.fromNamespaceAndPath(CarpetAjiAdditionMod.MOD_ID, name);
    }

    public static String getItemRegistryName(Item item){
        return BuiltInRegistries.ITEM.getKey(item).toString();
    }
}
