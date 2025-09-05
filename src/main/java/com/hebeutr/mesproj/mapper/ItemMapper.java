package com.hebeutr.mesproj.mapper;

import com.hebeutr.mesproj.model.Item;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ItemMapper {


    @Select("SELECT * FROM ITEM WHERE item_name = #{item_name}")
    public List<Item> getItemByName(String item_name);//根据name获取item
    @Select("SELECT * FROM ITEM WHERE item_id = #{item_id}")
    public Item getItemByItemId(int item_id);//根据item_id获取item
    @Select("SELECT * FROM ITEM")
    public List<Item> getAllItem();//获取所有item

    @Select("SELECT * FROM ITEM WHERE item_storehouseid = #{item_storehouseid}")
    public List<Item> getItemByStorehouseId(int item_storehouseid);//根据仓库id获取item

    @Insert(" INSERT INTO item (item_id, item_name, item_type, item_unit, item_num, item_price, item_priceunit, item_storeresource, item_desc, item_storehouseid)" +
            "        VALUES (#{item_id}, #{item_name}, #{item_type}, #{item_unit}, #{item_num}, #{item_price}, #{item_priceunit}, #{item_storeresource}, #{item_desc}, #{item_storehouseid})")
    public int addItem(Item item);//添加item

    @Update("UPDATE ITEM " +
            "SET item_name=#{item_name}, " +
            "item_type=#{item_type}, " +
            "item_unit=#{item_unit}," +
            "item_num=#{item_num}," +
            "item_price=#{item_price}," +
            "item_priceunit=#{item_priceunit}," +
            "item_desc=#{item_desc},"+
            "item_storeresource=#{item_storeresource}," +
            "item_storehouseid=#{item_storehouseid} " +
            "WHERE item_id=#{item_id}")
    public int updateItem(Item item);//更新item

    @Delete("DELETE FROM ITEM WHERE item_id=#{item_id}")
    public int deleteItem(int item_id);//删除item
}
