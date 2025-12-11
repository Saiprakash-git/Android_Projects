import 'package:flutter/services.dart';

class PythonExecutor {
  static const platform = MethodChannel('python_channel');

  Future<String> executeCode(String code) async {
    try {
      final result = await platform.invokeMethod('runPython', code);
      return result;
    } catch (e) {
      return 'Error: $e';
    }
  }
}