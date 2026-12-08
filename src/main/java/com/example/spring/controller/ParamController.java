package com.example.spring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class ParamController {

	@GetMapping("/get-param")
//  public String getParam(@RequestParam String greeting, 
//  public String getParam(@RequestParam(name="g") String greeting, // パラメータはg=になる
//    public String getParam(@RequestParam(required=false) String greeting, // パラメータの引数modelはヌル値、指定なしもOKとなる
    public String getParam(@RequestParam(defaultValue="(未設定)") String greeting, // 初期値送信、パラムに値ありでも実行されるもの
    Model model) {

    model.addAttribute("mGreeting", greeting);

    return "display";
  }

}
