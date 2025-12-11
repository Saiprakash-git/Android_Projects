import 'package:flutter/material.dart';
import 'python_execution.dart'; // Import the Python execution logic

void main() {
  runApp(CodeEditorDemo());
}

class CodeEditorDemo extends StatelessWidget {
  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      home: Scaffold(
        appBar: AppBar(title: Text('Python Code Editor')),
        body: CodeEditor(),
      ),
    );
  }
}

class CodeEditor extends StatefulWidget {
  @override
  _CodeEditorState createState() => _CodeEditorState();
}

class _CodeEditorState extends State<CodeEditor> {
  final PythonExecutor executor = PythonExecutor();
  String _output = '';
  String _code = '';

  void runCode() async {
    final result = await executor.executeCode(_code);
    setState(() => _output = result);
  }

  @override
  Widget build(BuildContext context) {
    return Column(
      children: [
        Expanded(
          child: TextField(
            maxLines: null,
            expands: true,
            decoration: InputDecoration(hintText: "Write Python code..."),
            onChanged: (value) => _code = value,
          ),
        ),
        ElevatedButton(
          onPressed: runCode,
          child: Text("Run Code"),
        ),
        Expanded(
          child: Text(_output),
        ),
      ],
    );
  }
}