package com.kiwa.booksys2.base;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

// 基本的一个工具类，脱离于项目的一个工具
public class GeneratorCRUD {
	// --- 【配置区域】 ---
	private static final String AUTHOR = "kiwa";
	private static final String BASE_PACKAGE = "com.kiwa.booksys2"; // 你的基础包名
	private static final String ENTITY_NAME = "Book"; // 想要生成的实体名
	private static final String TABLE_NAME = "book"; // 对应的数据库表名
	private static final String MODULE_NAME = ""; // 如果有子模块名可以填

	// 磁盘绝对路径（自动获取当前项目根目录）
	private static final String PROJECT_PATH = System.getProperty("user.dir");

	private static final String JAVA_PATH = PROJECT_PATH + "/src/main/java/" + BASE_PACKAGE.replace(".", "/");
	private static final String XML_PATH = PROJECT_PATH + "/src/main/resources/mapper";

	public static void main(String[] args) throws IOException {

		// 执行生成过程
		generateEntity();
		generateMapper();
		generateXml();
		generateService();
		generateServiceImpl();
		generateController();
		generateDTO();
		generateVO();

		System.out.println("✨ [OK] " + ENTITY_NAME + " 所有的三层架构代码已生成完毕！请刷新 Eclipse 项目。");
	}

	private static void generateEntity() throws IOException {
		String content = "package " + BASE_PACKAGE + ".domain;\n\n" + "import com.baomidou.mybatisplus.annotation.*;\n"
				+ "\n\n" + "\n" + "@TableName(\"" + TABLE_NAME + "\")\n" + "public class " + ENTITY_NAME + " {\n"
				+ "    @TableId(type = IdType.AUTO)\n" + "    private Long id;\n" + "}\n";
		writeFile(JAVA_PATH + "/domain/" + ENTITY_NAME + ".java", content);
	}

	private static void generateMapper() throws IOException {
		String content = "package " + BASE_PACKAGE + ".mapper;\n\n"
				+ "import com.baomidou.mybatisplus.core.mapper.BaseMapper;\n" + "import " + BASE_PACKAGE + ".domain."
				+ ENTITY_NAME + ";\n\n" + "public interface " + ENTITY_NAME + "Mapper extends BaseMapper<" + ENTITY_NAME
				+ "> {\n" + "}\n";
		writeFile(JAVA_PATH + "/mapper/" + ENTITY_NAME + "Mapper.java", content);
	}

	private static void generateXml() throws IOException {
		String content = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n"
				+ "<!DOCTYPE mapper PUBLIC \"-//mybatis.org//DTD Mapper 3.0//EN\" \"http://mybatis.org/dtd/mybatis-3-mapper.dtd\">\n"
				+ "<mapper namespace=\"" + BASE_PACKAGE + ".mapper." + ENTITY_NAME + "Mapper\">\n" + "</mapper>\n";
		writeFile(XML_PATH + "/" + ENTITY_NAME + "Mapper.xml", content);
	}

	private static void generateService() throws IOException {
		String content = "package " + BASE_PACKAGE + ".service;\n\n"
				+ "import com.baomidou.mybatisplus.extension.service.IService;\n" + "import " + BASE_PACKAGE
				+ ".domain." + ENTITY_NAME + ";\n\n" + "public interface I" + ENTITY_NAME + "Service extends IService<"
				+ ENTITY_NAME + "> {\n" + "}\n";
		writeFile(JAVA_PATH + "/service/I" + ENTITY_NAME + "Service.java", content);
	}

	private static void generateServiceImpl() throws IOException {
		String content = "package " + BASE_PACKAGE + ".service.Impl;\n\n"
				+ "import com.baomidou.mybatisplus.extension.service.Impl.ServiceImpl;\n" + "import " + BASE_PACKAGE
				+ ".domain." + ENTITY_NAME + ";\n" + "import " + BASE_PACKAGE + ".mapper." + ENTITY_NAME + "Mapper;\n"
				+ "import " + BASE_PACKAGE + ".service.I" + ENTITY_NAME + "Service;\n"
				+ "import org.springframework.stereotype.Service;\n\n" + "@Service\n" + "public class " + ENTITY_NAME
				+ "ServiceImpl extends ServiceImpl<" + ENTITY_NAME + "Mapper, " + ENTITY_NAME + "> Implements I"
				+ ENTITY_NAME + "Service {\n" + "}\n";
		writeFile(JAVA_PATH + "/service/Impl/" + ENTITY_NAME + "ServiceImpl.java", content);
	}

	private static void generateController() throws IOException {
		String content = "package " + BASE_PACKAGE + ".controller;\n\n"
				+ "import org.springframework.web.bind.annotation.*;\n" + "import " + BASE_PACKAGE + ".service.I"
				+ ENTITY_NAME + "Service;\n" + "import " + BASE_PACKAGE + ".domain." + ENTITY_NAME + ";\n"
				+ "import org.springframework.beans.factory.annotation.Autowired;\n" + "import java.util.List;\n\n"
				+ "@RestController\n" + "@RequestMapping(\"/" + ENTITY_NAME.toLowerCase() + "\")\n" + "public class "
				+ ENTITY_NAME + "Controller {\n\n" + "    @Autowired\n" + "    private I" + ENTITY_NAME
				+ "Service service;\n\n" + "    @GetMapping(\"/list\")\n" + "    public List<" + ENTITY_NAME
				+ "> list() { return service.list(); }\n\n" + "    @PostMapping(\"/save\")\n"
				+ "    public boolean save(@RequestBody " + ENTITY_NAME
				+ " domain) { return service.save(domain); }\n\n" + "    @DeleteMapping(\"/{id}\")\n"
				+ "    public boolean delete(@PathVariable Long id) { return service.removeById(id); }\n" + "}\n";
		writeFile(JAVA_PATH + "/controller/" + ENTITY_NAME + "Controller.java", content);
	}

	private static void generateDTO() throws IOException {
		String content = "package " + BASE_PACKAGE + ".domain.vo;\n\n\npublic class " + ENTITY_NAME + "VO {}";
		writeFile(JAVA_PATH + "/domain/vo/" + ENTITY_NAME + "VO.java", content);
	}

	private static void generateVO() throws IOException {
		String content = "package " + BASE_PACKAGE + ".domain.vi;\n\npublic class " + ENTITY_NAME + "VI {}";
		writeFile(JAVA_PATH + "/domain/vi/" + ENTITY_NAME + "VI.java", content);
	}

	// 辅助方法：写文件并自动创建目录
	private static void writeFile(String filePath, String content) throws IOException {
		File file = new File(filePath);
		if (!file.getParentFile().exists()) {
			file.getParentFile().mkdirs();
		}
		try (FileWriter writer = new FileWriter(file)) {
			writer.write(content);
		}
	}
}
