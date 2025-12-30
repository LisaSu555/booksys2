package com.kiwa.booksys2.domain;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kiwa.booksys2.base.Enum.DeleteStatusEnum;

@TableName("book")
public class Book {

	@TableId(type = IdType.AUTO)
	private Integer id;

	private String name;

	private BigDecimal price;

	@TableField("`delete`") // 注意：这里直接在注解里写死反引号
	private DeleteStatusEnum delete;

	public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public void setDelete(DeleteStatusEnum isDeleted) {
		this.delete = isDeleted;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public DeleteStatusEnum getDelete() {
		return delete;
	}

}
