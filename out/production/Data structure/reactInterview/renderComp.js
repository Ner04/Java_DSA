const ChildComponent = () =>{
    return <p> this is a child ChildComponent !!</p>
};

const ParentComponent = () =>{
    return (
        <div>
          <h2> Parent Component</h2>
          <ChildComponent/>
        </div>
    );
};

export default ParentComponent;




ParentComponent
this is the child ChildComponent !!